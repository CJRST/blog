package com.cjr.blog.service;

import com.cjr.blog.dto.request.TaxonomyRequest;
import com.cjr.blog.dto.response.TaxonomyResponse;

import java.util.List;

public interface TaxonomyService {
    List<TaxonomyResponse> listCategories();

    List<TaxonomyResponse> listTags();

    TaxonomyResponse createCategory(TaxonomyRequest request);

    TaxonomyResponse updateCategory(Long id, TaxonomyRequest request);

    void deleteCategory(Long id);

    TaxonomyResponse createTag(TaxonomyRequest request);

    TaxonomyResponse updateTag(Long id, TaxonomyRequest request);

    void deleteTag(Long id);
}
