package com.cjr.blog.controller.admin;

import com.cjr.blog.config.ApiPaths;
import com.cjr.blog.dto.response.CommentResponse;
import com.cjr.blog.service.CommentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiPaths.INTERNAL_PREFIX + "/admin/comments")
public class AdminCommentController {

    private final CommentService commentService;

    public AdminCommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping("/pending")
    public List<CommentResponse> listPending() {
        return commentService.listPending();
    }

    @PatchMapping("/{id}/approve")
    public CommentResponse approve(@PathVariable Long id,
                                   @RequestParam(defaultValue = "true") boolean approved) {
        return commentService.approve(id, approved);
    }
}
