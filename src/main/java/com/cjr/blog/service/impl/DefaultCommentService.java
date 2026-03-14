package com.cjr.blog.service.impl;

import com.cjr.blog.dto.request.CommentCreateRequest;
import com.cjr.blog.dto.response.CommentResponse;
import com.cjr.blog.domain.entity.Comment;
import com.cjr.blog.domain.entity.Post;
import com.cjr.blog.domain.repository.CommentRepository;
import com.cjr.blog.domain.repository.PostRepository;
import com.cjr.blog.service.CommentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class DefaultCommentService implements CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;

    public DefaultCommentService(CommentRepository commentRepository, PostRepository postRepository) {
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
    }

    @Override
    @Transactional
    public CommentResponse create(CommentCreateRequest request) {
        Post post = postRepository.findById(request.postId())
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Post not found"));

        Comment comment = new Comment();
        comment.setPost(post);
        comment.setAuthorName(request.authorName());
        comment.setAuthorEmail(request.authorEmail());
        comment.setContent(request.content());
        comment.setApproved(false);

        Comment saved = commentRepository.save(comment);
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CommentResponse> listApprovedByPost(Long postId) {
        return commentRepository.findByPostIdAndApprovedTrueOrderByCreatedAtAsc(postId)
                .stream().map(this::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<CommentResponse> listPending() {
        return commentRepository.findByApprovedFalseOrderByCreatedAtDesc()
                .stream().map(this::toResponse).toList();
    }

    @Override
    @Transactional
    public CommentResponse approve(Long id, boolean approved) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Comment not found"));
        comment.setApproved(approved);
        Comment saved = commentRepository.save(comment);
        return toResponse(saved);
    }

    private CommentResponse toResponse(Comment comment) {
        return new CommentResponse(
                comment.getId(),
                comment.getPost().getId(),
                comment.getAuthorName(),
                comment.getContent(),
                comment.isApproved(),
                comment.getCreatedAt()
        );
    }
}
