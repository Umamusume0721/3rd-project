package com.teamcollab.team.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 团队表实体类
 */
@Data
public class Team {
    /** 团队ID */
    private Long teamId;

    /** 团队名称 */
    private String teamName;

    /** 显示顺序 */
    private Integer sortOrder;

    /** 负责人ID (关联 user.user_id) */
    private Long leaderId;

    /** 创建时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}
