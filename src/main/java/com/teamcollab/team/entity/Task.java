package com.teamcollab.team.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 任务表实体类
 */
@Data
public class Task {
    /** 任务ID */
    private Long taskId;

    /** 任务名称 */
    private String taskName;

    /** 显示顺序 */
    private Integer sortOrder;

    /** 负责人ID (关联 user.user_id) */
    private Long leaderId;

    /** 优先级（1低，2中，3高） */
    private Integer priority;

    /** 状态（1待办，2进行中，3已完成，4已取消） */
    private Integer status;

    /** 截止时间 */
    private LocalDateTime deadline;

    /** 详情 */
    private String detail;

    /** 任务所属项目ID (关联 project.project_id) */
    private Long projectId;

    /** 创建时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}