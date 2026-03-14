package com.cjr.blog.service.impl;

import com.cjr.blog.dto.request.TaxonomyRequest;
import com.cjr.blog.dto.response.TaxonomyResponse;
import com.cjr.blog.domain.entity.Category;
import com.cjr.blog.domain.entity.Tag;
import com.cjr.blog.domain.repository.CategoryRepository;
import com.cjr.blog.domain.repository.TagRepository;
import com.cjr.blog.service.TaxonomyService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class DefaultTaxonomyService implements TaxonomyService {

    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;

    public DefaultTaxonomyService(CategoryRepository categoryRepository, TagRepository tagRepository) {
        this.categoryRepository = categoryRepository;
        this.tagRepository = tagRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaxonomyResponse> listCategories() {
        return categoryRepository.findAll().stream()
                .map(category -> new TaxonomyResponse(category.getId(), category.getName(), category.getSlug()))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaxonomyResponse> listTags() {
        return tagRepository.findAll().stream()
                .map(tag -> new TaxonomyResponse(tag.getId(), tag.getName(), tag.getSlug()))
                .toList();
    }

    @Override
    @Transactional
    public TaxonomyResponse createCategory(TaxonomyRequest request) {
        Category category = new Category();
        category.setName(request.name());
        category.setSlug(request.slug());
        Category saved = categoryRepository.save(category);
        return new TaxonomyResponse(saved.getId(), saved.getName(), saved.getSlug());
    }

    @Override
    @Transactional
    public TaxonomyResponse updateCategory(Long id, TaxonomyRequest request) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Category not found"));
        category.setName(request.name());
        category.setSlug(request.slug());
        Category saved = categoryRepository.save(category);
        return new TaxonomyResponse(saved.getId(), saved.getName(), saved.getSlug());
    }

    @Override
    @Transactional
    public void deleteCategory(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Category not found");
        }
        categoryRepository.deleteById(id);
    }

    @Override
    @Transactional
    public TaxonomyResponse createTag(TaxonomyRequest request) {
        Tag tag = new Tag();
        tag.setName(request.name());
        tag.setSlug(request.slug());
        Tag saved = tagRepository.save(tag);
        return new TaxonomyResponse(saved.getId(), saved.getName(), saved.getSlug());
    }

    @Override
    @Transactional
    public TaxonomyResponse updateTag(Long id, TaxonomyRequest request) {
        Tag tag = tagRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Tag not found"));
        tag.setName(request.name());
        tag.setSlug(request.slug());
        Tag saved = tagRepository.save(tag);
        return new TaxonomyResponse(saved.getId(), saved.getName(), saved.getSlug());
    }

    @Override
    @Transactional
    public void deleteTag(Long id) {
        if (!tagRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Tag not found");
        }
        tagRepository.deleteById(id);
    }
}
