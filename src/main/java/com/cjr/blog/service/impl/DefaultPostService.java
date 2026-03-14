package com.cjr.blog.service.impl;

import com.cjr.blog.dto.request.PostUpsertRequest;
import com.cjr.blog.dto.response.PostDetailResponse;
import com.cjr.blog.dto.response.PostSummaryResponse;
import com.cjr.blog.domain.entity.Category;
import com.cjr.blog.domain.entity.Post;
import com.cjr.blog.domain.entity.Tag;
import com.cjr.blog.domain.repository.CategoryRepository;
import com.cjr.blog.domain.repository.PostRepository;
import com.cjr.blog.domain.repository.TagRepository;
import com.cjr.blog.service.MarkdownService;
import com.cjr.blog.service.PostService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Duration;
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class DefaultPostService implements PostService {

    private static final String RENDER_CACHE_PREFIX = "blog:post:rendered:";

    private final PostRepository postRepository;
    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;
    private final MarkdownService markdownService;
    private final StringRedisTemplate redisTemplate;

    public DefaultPostService(PostRepository postRepository,
                              CategoryRepository categoryRepository,
                              TagRepository tagRepository,
                              MarkdownService markdownService,
                              StringRedisTemplate redisTemplate) {
        this.postRepository = postRepository;
        this.categoryRepository = categoryRepository;
        this.tagRepository = tagRepository;
        this.markdownService = markdownService;
        this.redisTemplate = redisTemplate;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PostSummaryResponse> listPublished(int page, int size) {
        PageRequest pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "publishedAt"));
        return postRepository.findByPublishedTrueOrderByPublishedAtDesc(pageable).map(this::toSummary);
    }

    @Override
    @Transactional
    public PostDetailResponse getPublishedBySlug(String slug) {
        Post post = postRepository.findBySlugAndPublishedTrue(slug)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Post not found"));

        String cacheKey = RENDER_CACHE_PREFIX + slug;
        String rendered = redisTemplate.opsForValue().get(cacheKey);
        if (rendered == null || rendered.isBlank()) {
            rendered = post.getRenderedContent();
            if (rendered == null || rendered.isBlank()) {
                rendered = markdownService.render(post.getMarkdownContent());
            }
            redisTemplate.opsForValue().set(cacheKey, rendered, Duration.ofMinutes(30));
        }

        post.setViewCount(post.getViewCount() + 1);
        postRepository.save(post);

        return toDetail(post, rendered);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PostSummaryResponse> listAll(int page, int size) {
        PageRequest pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "updatedAt"));
        return postRepository.findAll(pageable).map(this::toSummary);
    }

    @Override
    @Transactional
    public PostDetailResponse create(PostUpsertRequest request) {
        Post post = new Post();
        applyUpsert(post, request);
        Post saved = postRepository.save(post);
        return toDetail(saved, saved.getRenderedContent());
    }

    @Override
    @Transactional
    public PostDetailResponse update(Long id, PostUpsertRequest request) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Post not found"));
        applyUpsert(post, request);
        Post saved = postRepository.save(post);
        redisTemplate.delete(RENDER_CACHE_PREFIX + saved.getSlug());
        return toDetail(saved, saved.getRenderedContent());
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Post not found"));
        redisTemplate.delete(RENDER_CACHE_PREFIX + post.getSlug());
        postRepository.delete(post);
    }

    private void applyUpsert(Post post, PostUpsertRequest request) {
        post.setTitle(request.title());
        post.setSlug(request.slug());
        post.setSummary(request.summary());
        post.setMarkdownContent(request.markdownContent());
        post.setRenderedContent(markdownService.render(request.markdownContent()));

        boolean published = Boolean.TRUE.equals(request.published());
        post.setPublished(published);
        if (published && post.getPublishedAt() == null) {
            post.setPublishedAt(OffsetDateTime.now());
        }
        if (!published) {
            post.setPublishedAt(null);
        }

        Category category = null;
        if (request.categoryId() != null) {
            category = categoryRepository.findById(request.categoryId())
                    .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Category not found"));
        }
        post.setCategory(category);

        Set<Tag> tags = new HashSet<>();
        if (request.tagIds() != null && !request.tagIds().isEmpty()) {
            tags.addAll(tagRepository.findAllById(request.tagIds()));
        }
        post.setTags(tags);
    }

    private PostSummaryResponse toSummary(Post post) {
        List<String> tags = post.getTags() == null
                ? Collections.emptyList()
                : post.getTags().stream().map(Tag::getName).sorted().toList();

        String category = post.getCategory() == null ? null : post.getCategory().getName();

        return new PostSummaryResponse(
                post.getId(),
                post.getTitle(),
                post.getSlug(),
                post.getSummary(),
                post.getPublishedAt(),
                category,
                tags
        );
    }

    private PostDetailResponse toDetail(Post post, String renderedContent) {
        List<String> tags = post.getTags() == null
                ? Collections.emptyList()
                : post.getTags().stream().map(Tag::getName).sorted().toList();

        String category = post.getCategory() == null ? null : post.getCategory().getName();

        return new PostDetailResponse(
                post.getId(),
                post.getTitle(),
                post.getSlug(),
                post.getMarkdownContent(),
                renderedContent,
                post.getSummary(),
                post.getPublishedAt(),
                post.getViewCount(),
                category,
                tags
        );
    }
}
