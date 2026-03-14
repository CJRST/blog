package com.cjr.blog.controller.publicapi;

import com.cjr.blog.config.ApiPaths;
import com.cjr.blog.dto.request.CommentCreateRequest;
import com.cjr.blog.dto.response.CommentResponse;
import com.cjr.blog.dto.response.PostDetailResponse;
import com.cjr.blog.dto.response.PostSummaryResponse;
import com.cjr.blog.dto.response.TaxonomyResponse;
import com.cjr.blog.domain.entity.VisitLog;
import com.cjr.blog.domain.repository.VisitLogRepository;
import com.cjr.blog.service.CommentService;
import com.cjr.blog.service.PostService;
import com.cjr.blog.service.TaxonomyService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiPaths.INTERNAL_PREFIX)
public class PublicController {

    private final PostService postService;
    private final TaxonomyService taxonomyService;
    private final CommentService commentService;
    private final VisitLogRepository visitLogRepository;

    public PublicController(PostService postService,
                            TaxonomyService taxonomyService,
                            CommentService commentService,
                            VisitLogRepository visitLogRepository) {
        this.postService = postService;
        this.taxonomyService = taxonomyService;
        this.commentService = commentService;
        this.visitLogRepository = visitLogRepository;
    }

    @GetMapping("/posts")
    public Page<PostSummaryResponse> listPosts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            HttpServletRequest request) {
        saveVisitLog(request);
        return postService.listPublished(page, size);
    }

    @GetMapping("/posts/{slug}")
    public PostDetailResponse getPost(@PathVariable String slug, HttpServletRequest request) {
        saveVisitLog(request);
        return postService.getPublishedBySlug(slug);
    }

    @GetMapping("/posts/{postId}/comments")
    public List<CommentResponse> listComments(@PathVariable Long postId) {
        return commentService.listApprovedByPost(postId);
    }

    @PostMapping("/comments")
    public CommentResponse createComment(@Valid @RequestBody CommentCreateRequest request) {
        return commentService.create(request);
    }

    @GetMapping("/categories")
    public List<TaxonomyResponse> listCategories() {
        return taxonomyService.listCategories();
    }

    @GetMapping("/tags")
    public List<TaxonomyResponse> listTags() {
        return taxonomyService.listTags();
    }

    private void saveVisitLog(HttpServletRequest request) {
        VisitLog log = new VisitLog();
        log.setPath(request.getRequestURI());
        log.setIpAddress(request.getRemoteAddr() == null ? "unknown" : request.getRemoteAddr());
        log.setUserAgent(request.getHeader("User-Agent"));
        visitLogRepository.save(log);
    }
}
