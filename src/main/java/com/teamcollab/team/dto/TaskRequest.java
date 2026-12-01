package com.teamcollab.team.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TaskRequest {

    @NotBlank(message = "任务名称不能为空")
    @Size(max = 200, message = "任务名称不能超过 200 个字符")
    private String taskName;

    private Integer sortOrder;
    private Long leaderId;

    @Min(value = 1, message = "优先级只能是 1、2 或 3")
    @Max(value = 3, message = "优先级只能是 1、2 或 3")
    private Integer priority;

    @Min(value = 1, message = "任务状态只能是 1 到 4")
    @Max(value = 4, message = "任务状态只能是 1 到 4")
    private Integer status;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deadline;

    private String detail;

    @NotNull(message = "所属项目 ID 不能为空")
    @Positive(message = "所属项目 ID 必须为正数")
    private Long projectId;
}
