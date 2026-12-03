package com.teamcollab.team.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TaskStatusRequest {

    @NotNull(message = "任务状态不能为空")
    @Min(value = 1, message = "看板任务状态只能是 1、2 或 3")
    @Max(value = 3, message = "看板任务状态只能是 1、2 或 3")
    private Integer status;
}
