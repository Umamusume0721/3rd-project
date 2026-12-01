package com.teamcollab.team.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ProjectRequest {

    @NotBlank(message = "项目名称不能为空")
    @Size(max = 200, message = "项目名称不能超过 200 个字符")
    private String projectName;

    private Integer sortOrder;
    private Long leaderId;
    private LocalDate workDeadline;

    @NotNull(message = "所属团队 ID 不能为空")
    @Positive(message = "所属团队 ID 必须为正数")
    private Long teamId;
}
