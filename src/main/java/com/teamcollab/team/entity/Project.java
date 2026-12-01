package com.teamcollab.team.entity;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 项目表实体类
 */
@Data
public class Project {
    /** 项目ID */
    private Long projectId;

    /** 项目名称 */
    private String projectName;

    /** 显示顺序 */
    private Integer sortOrder;

    /** 负责人ID (关联 user.user_id) */
    private Long leaderId;

    /** 工作期限 */
    private LocalDate workDeadline;

    /** 项目所属团队ID (关联 team.team_id) */
    private Long teamId;

    /** 创建时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}