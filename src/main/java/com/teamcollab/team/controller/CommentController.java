package com.teamcollab.team.controller;

import com.teamcollab.common.R;
import com.teamcollab.security.RequirePermission;
import com.teamcollab.team.dto.CreateCommentRequest;
import com.teamcollab.team.entity.Comment;
import com.teamcollab.team.service.CommentService;
import com.teamcollab.user.constant.PermCodes;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/auth/api/comment")
public class CommentController {
    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping("/{id}")
    @RequirePermission(PermCodes.COMMENT_READ)
    public R<List<Comment>> readTaskComments(@PathVariable Long id) {
        return R.ok(commentService.listByTaskId(id));
    }

    @PostMapping
    @RequirePermission(PermCodes.COMMENT_WRITE)
    public R<Comment> createComment(@Valid @RequestBody CreateCommentRequest request) {
        return R.ok(commentService.create(request));
    }
}
