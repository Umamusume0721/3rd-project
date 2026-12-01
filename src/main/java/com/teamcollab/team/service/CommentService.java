package com.teamcollab.team.service;

import com.teamcollab.common.BizException;
import com.teamcollab.common.ErrorCode;
import com.teamcollab.security.UserContext;
import com.teamcollab.team.dto.CreateCommentRequest;
import com.teamcollab.team.entity.Comment;
import com.teamcollab.team.entity.Task;
import com.teamcollab.team.mapper.CommentMapper;
import com.teamcollab.team.mapper.TaskMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {

    private final CommentMapper commentMapper;
    private final TaskMapper taskMapper;

    public CommentService(CommentMapper commentMapper, TaskMapper taskMapper) {
        this.commentMapper = commentMapper;
        this.taskMapper = taskMapper;
    }

    public List<Comment> listByTaskId(Long taskId) {
        requireTask(taskId);
        return commentMapper.selectByTaskId(taskId);
    }

    public Comment create(CreateCommentRequest request) {
        if (request == null || request.getTaskId() == null
                || request.getContent() == null || request.getContent().isBlank()
                || request.getContent().length() > 1000) {
            throw new BizException(ErrorCode.PARAM_ERROR, "任务 ID 和评论内容不合法");
        }

        requireTask(request.getTaskId());

        Comment comment = new Comment();
        comment.setTaskId(request.getTaskId());
        comment.setCommenterId(UserContext.getUserId());
        comment.setContent(request.getContent().trim());
        if (commentMapper.insert(comment) != 1) {
            throw new BizException(ErrorCode.SERVER_ERROR, "评论创建失败");
        }
        Comment created = commentMapper.selectById(comment.getCommentId());
        if (created == null) {
            throw new BizException(ErrorCode.SERVER_ERROR, "评论创建后读取失败");
        }
        return created;
    }

    private Task requireTask(Long taskId) {
        if (taskId == null || taskId <= 0) {
            throw new BizException(ErrorCode.PARAM_ERROR, "任务 ID 不合法");
        }
        Task task = taskMapper.selectById(taskId);
        if (task == null) {
            throw new BizException(ErrorCode.NOT_FOUND, "任务不存在");
        }
        return task;
    }

}
