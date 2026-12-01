package com.teamcollab.team.vo;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class TeamVO {
    private Long teamId;
    private String teamName;
    private Integer sortOrder;

    // 关联信息：负责人姓名（由 leader_id 关联查询得出）
    private String leaderName;

    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    // 一对多关系：团队下的项目列表
    private List<ProjectVO> projects;
}