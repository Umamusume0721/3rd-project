package com.teamcollab.team.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 评论表实体类
 */
@Data
public class Comment {
    /** 评论ID */
    private Long commentId;

    /** 评论人ID (关联 user.user_id) */
    private Long commenterId;

    /** 评论内容 */
    private String content;

    /** 评论时间 */
    private LocalDateTime commentTime;

    /** 评论所属任务ID (关联 task.task_id) */
    private Long taskId;
}
