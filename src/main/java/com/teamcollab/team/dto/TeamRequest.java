package com.teamcollab.team.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TeamRequest {

    @NotBlank(message = "团队名称不能为空")
    @Size(max = 100, message = "团队名称不能超过 100 个字符")
    private String teamName;

    private Integer sortOrder;
    private Long leaderId;
}
