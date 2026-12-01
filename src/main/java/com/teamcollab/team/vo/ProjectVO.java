package com.teamcollab.team.vo;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class ProjectVO {
    private Long projectId;
    private String projectName;
    private Integer sortOrder;

    // 关联信息：负责人姓名
    private String leaderName;

    private LocalDate workDeadline;

    // 关联信息：所属团队名称（由 team_id 关联查询得出）
    private String teamName;

    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
