package com.cjr.blog.controller.admin;

import com.cjr.blog.config.ApiPaths;
import com.cjr.blog.dto.request.TaxonomyRequest;
import com.cjr.blog.dto.response.TaxonomyResponse;
import com.cjr.blog.service.TaxonomyService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiPaths.INTERNAL_PREFIX + "/admin")
public class AdminTaxonomyController {

    private final TaxonomyService taxonomyService;

    public AdminTaxonomyController(TaxonomyService taxonomyService) {
        this.taxonomyService = taxonomyService;
    }

    @GetMapping("/categories")
    public List<TaxonomyResponse> listCategories() {
        return taxonomyService.listCategories();
    }

    @PostMapping("/categories")
    public TaxonomyResponse createCategory(@Valid @RequestBody TaxonomyRequest request) {
        return taxonomyService.createCategory(request);
    }

    @PutMapping("/categories/{id}")
    public TaxonomyResponse updateCategory(@PathVariable Long id, @Valid @RequestBody TaxonomyRequest request) {
        return taxonomyService.updateCategory(id, request);
    }

    @DeleteMapping("/categories/{id}")
    public void deleteCategory(@PathVariable Long id) {
        taxonomyService.deleteCategory(id);
    }

    @GetMapping("/tags")
    public List<TaxonomyResponse> listTags() {
        return taxonomyService.listTags();
    }

    @PostMapping("/tags")
    public TaxonomyResponse createTag(@Valid @RequestBody TaxonomyRequest request) {
        return taxonomyService.createTag(request);
    }

    @PutMapping("/tags/{id}")
    public TaxonomyResponse updateTag(@PathVariable Long id, @Valid @RequestBody TaxonomyRequest request) {
        return taxonomyService.updateTag(id, request);
    }

    @DeleteMapping("/tags/{id}")
    public void deleteTag(@PathVariable Long id) {
        taxonomyService.deleteTag(id);
    }
}
