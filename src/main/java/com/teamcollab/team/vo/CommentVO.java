package com.teamcollab.team.vo;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CommentVO {
    private Long commentId;

    // 关联信息：评论人姓名（由 commenter_id 关联查询得出）
    private String commenterName;

    private String content;
    private LocalDateTime commentTime;

    // 如果需要，也可以带上所属任务的 ID 或名称
    private Long taskId;
    private String taskName;
}