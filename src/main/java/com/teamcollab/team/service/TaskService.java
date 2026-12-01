package com.teamcollab.team.service;

import com.teamcollab.common.BizException;
import com.teamcollab.common.ErrorCode;
import com.teamcollab.team.dto.TaskRequest;
import com.teamcollab.team.entity.Project;
import com.teamcollab.team.entity.Task;
import com.teamcollab.team.mapper.ProjectMapper;
import com.teamcollab.team.mapper.TaskMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskMapper taskMapper;
    private final ProjectMapper projectMapper;

    public TaskService(TaskMapper taskMapper, ProjectMapper projectMapper) {
        this.taskMapper = taskMapper;
        this.projectMapper = projectMapper;
    }

    public List<Task> listByProjectId(Long projectId) {
        requireProject(projectId);
        return taskMapper.selectByProjectId(projectId);
    }

    public Task create(TaskRequest request) {
        requireProject(request.getProjectId());

        Task task = new Task();
        task.setTaskName(request.getTaskName().trim());
        task.setSortOrder(request.getSortOrder() == null ? 0 : request.getSortOrder());
        task.setLeaderId(request.getLeaderId());
        task.setPriority(request.getPriority() == null ? 2 : request.getPriority());
        task.setStatus(request.getStatus() == null ? 1 : request.getStatus());
        task.setDeadline(request.getDeadline());
        task.setDetail(request.getDetail());
        task.setProjectId(request.getProjectId());
        if (taskMapper.insert(task) != 1) {
            throw new BizException(ErrorCode.SERVER_ERROR, "任务创建失败");
        }
        return task;
    }

    public Task update(Long taskId, TaskRequest request) {
        Task task = requireTask(taskId);
        requireProject(request.getProjectId());

        task.setTaskName(request.getTaskName().trim());
        task.setProjectId(request.getProjectId());
        if (request.getSortOrder() != null) {
            task.setSortOrder(request.getSortOrder());
        }
        if (request.getLeaderId() != null) {
            task.setLeaderId(request.getLeaderId());
        }
        if (request.getPriority() != null) {
            task.setPriority(request.getPriority());
        }
        if (request.getStatus() != null) {
            task.setStatus(request.getStatus());
        }
        if (request.getDeadline() != null) {
            task.setDeadline(request.getDeadline());
        }
        if (request.getDetail() != null) {
            task.setDetail(request.getDetail());
        }
        if (taskMapper.updateById(task) != 1) {
            throw new BizException(ErrorCode.NOT_FOUND, "任务不存在");
        }
        return requireTask(taskId);
    }

    private Task requireTask(Long taskId) {
        if (taskId == null || taskId <= 0) {
            throw new BizException(ErrorCode.PARAM_ERROR, "任务 ID 不合法");
        }
        Task task = taskMapper.selectById(taskId);
        if (task == null) {
            throw new BizException(ErrorCode.NOT_FOUND, "任务不存在");
        }
        return task;
    }

    private Project requireProject(Long projectId) {
        if (projectId == null || projectId <= 0) {
            throw new BizException(ErrorCode.PARAM_ERROR, "项目 ID 不合法");
        }
        Project project = projectMapper.selectById(projectId);
        if (project == null) {
            throw new BizException(ErrorCode.NOT_FOUND, "项目不存在");
        }
        return project;
    }
}
