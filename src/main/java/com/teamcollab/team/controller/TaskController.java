package com.teamcollab.team.controller;

import com.teamcollab.common.R;
import com.teamcollab.security.RequirePermission;
import com.teamcollab.team.dto.TaskRequest;
import com.teamcollab.team.dto.TaskStatusRequest;
import com.teamcollab.team.entity.Task;
import com.teamcollab.team.service.TaskService;
import com.teamcollab.team.vo.TaskBoardVO;
import com.teamcollab.team.vo.TaskVO;
import com.teamcollab.user.constant.PermCodes;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/auth/api/task")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/{id}")
    @RequirePermission(PermCodes.TASK_READ)
    public R<List<Task>> listByProject(@PathVariable Long id) {
        return R.ok(taskService.listByProjectId(id));
    }

    @GetMapping("/{projectId}/board")
    @RequirePermission(PermCodes.TASK_READ)
    public R<TaskBoardVO> getBoard(@PathVariable Long projectId) {
        return R.ok(taskService.getBoard(projectId));
    }

    @PostMapping
    @RequirePermission(PermCodes.TASK_WRITE)
    public R<Task> create(@Valid @RequestBody TaskRequest request) {
        return R.ok(taskService.create(request));
    }

    @PutMapping("/{id}")
    @RequirePermission(PermCodes.TASK_UPDATE)
    public R<Task> update(@PathVariable Long id, @Valid @RequestBody TaskRequest request) {
        return R.ok(taskService.update(id, request));
    }

    @PutMapping("/{id}/status")
    @RequirePermission(PermCodes.TASK_UPDATE)
    public R<TaskVO> updateStatus(@PathVariable Long id, @Valid @RequestBody TaskStatusRequest request) {
        return R.ok(taskService.updateStatus(id, request));
    }
}
