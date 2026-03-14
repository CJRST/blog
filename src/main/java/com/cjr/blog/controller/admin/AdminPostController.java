package com.cjr.blog.controller.admin;

import com.cjr.blog.config.ApiPaths;
import com.cjr.blog.dto.request.PostUpsertRequest;
import com.cjr.blog.dto.response.PostDetailResponse;
import com.cjr.blog.dto.response.PostSummaryResponse;
import com.cjr.blog.service.PostService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(ApiPaths.INTERNAL_PREFIX + "/admin/posts")
public class AdminPostController {

    private final PostService postService;

    public AdminPostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping
    public Page<PostSummaryResponse> list(@RequestParam(defaultValue = "0") int page,
                                          @RequestParam(defaultValue = "10") int size) {
        return postService.listAll(page, size);
    }

    @PostMapping
    public PostDetailResponse create(@Valid @RequestBody PostUpsertRequest request) {
        return postService.create(request);
    }

    @PutMapping("/{id}")
    public PostDetailResponse update(@PathVariable Long id, @Valid @RequestBody PostUpsertRequest request) {
        return postService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        postService.delete(id);
    }
}
