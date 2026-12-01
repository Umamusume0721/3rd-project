package com.teamcollab.team.service;

import com.teamcollab.common.BizException;
import com.teamcollab.common.ErrorCode;
import com.teamcollab.team.dto.ProjectRequest;
import com.teamcollab.team.entity.Project;
import com.teamcollab.team.entity.Task;
import com.teamcollab.team.entity.Team;
import com.teamcollab.team.mapper.CommentMapper;
import com.teamcollab.team.mapper.ProjectMapper;
import com.teamcollab.team.mapper.TaskMapper;
import com.teamcollab.team.mapper.TeamMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProjectService {

    private final ProjectMapper projectMapper;
    private final TeamMapper teamMapper;
    private final TaskMapper taskMapper;
    private final CommentMapper commentMapper;

    public ProjectService(ProjectMapper projectMapper, TeamMapper teamMapper,
                          TaskMapper taskMapper, CommentMapper commentMapper) {
        this.projectMapper = projectMapper;
        this.teamMapper = teamMapper;
        this.taskMapper = taskMapper;
        this.commentMapper = commentMapper;
    }

    public List<Project> listByTeamId(Long teamId) {
        requireTeam(teamId);
        return projectMapper.selectByTeamId(teamId);
    }

    public Project create(ProjectRequest request) {
        requireTeam(request.getTeamId());

        Project project = new Project();
        project.setProjectName(request.getProjectName().trim());
        project.setSortOrder(request.getSortOrder() == null ? 0 : request.getSortOrder());
        project.setLeaderId(request.getLeaderId());
        project.setWorkDeadline(request.getWorkDeadline());
        project.setTeamId(request.getTeamId());
        if (projectMapper.insert(project) != 1) {
            throw new BizException(ErrorCode.SERVER_ERROR, "项目创建失败");
        }
        return project;
    }

    public Project update(Long projectId, ProjectRequest request) {
        Project project = requireProject(projectId);
        requireTeam(request.getTeamId());

        project.setProjectName(request.getProjectName().trim());
        project.setTeamId(request.getTeamId());
        if (request.getSortOrder() != null) {
            project.setSortOrder(request.getSortOrder());
        }
        if (request.getLeaderId() != null) {
            project.setLeaderId(request.getLeaderId());
        }
        if (request.getWorkDeadline() != null) {
            project.setWorkDeadline(request.getWorkDeadline());
        }
        if (projectMapper.updateById(project) != 1) {
            throw new BizException(ErrorCode.NOT_FOUND, "项目不存在");
        }
        return requireProject(projectId);
    }

    @Transactional(rollbackFor = Exception.class)
    public void delete(Long projectId) {
        Project project = requireProject(projectId);
        List<Task> tasks = taskMapper.selectByProjectId(projectId);
        if (tasks.stream().anyMatch(task -> task.getStatus() == null || task.getStatus() != 3)) {
            throw new BizException(ErrorCode.PARAM_ERROR, "该项目下存在未完成任务，无法删除");
        }

        commentMapper.deleteByProjectId(projectId);
        taskMapper.deleteByProjectId(projectId);
        if (projectMapper.deleteById(project.getProjectId()) != 1) {
            throw new BizException(ErrorCode.NOT_FOUND, "项目不存在");
        }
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

    private Team requireTeam(Long teamId) {
        if (teamId == null || teamId <= 0) {
            throw new BizException(ErrorCode.PARAM_ERROR, "团队 ID 不合法");
        }
        Team team = teamMapper.selectById(teamId);
        if (team == null) {
            throw new BizException(ErrorCode.NOT_FOUND, "团队不存在");
        }
        return team;
    }
}
