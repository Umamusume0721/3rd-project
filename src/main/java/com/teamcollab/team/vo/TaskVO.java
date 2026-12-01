package com.teamcollab.team.vo;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class TaskVO {
    private Long taskId;
    private String taskName;
    private Integer sortOrder;

    // 关联信息：负责人姓名
    private String leaderName;

    // 字典翻译：前端直接展示 "高/中/低"，而不是 1/2/3
    private String priorityLabel;

    // 字典翻译：前端直接展示 "待办/进行中/已完成"
    private String statusLabel;

    private LocalDateTime deadline;
    private String detail;

    // 关联信息：所属项目名称
    private String projectName;

    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    // 一对多关系：任务下的评论列表
    private List<CommentVO> comments;
}