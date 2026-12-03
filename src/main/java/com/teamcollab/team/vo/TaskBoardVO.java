package com.teamcollab.team.vo;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class TaskBoardVO {
    private Long projectId;
    private String projectName;
    private List<TaskVO> todo = new ArrayList<>();
    private List<TaskVO> inProgress = new ArrayList<>();
    private List<TaskVO> completed = new ArrayList<>();
}
