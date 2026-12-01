package com.teamcollab.team.service;

import com.teamcollab.common.BizException;
import com.teamcollab.team.entity.Project;
import com.teamcollab.team.entity.Task;
import com.teamcollab.team.mapper.CommentMapper;
import com.teamcollab.team.mapper.ProjectMapper;
import com.teamcollab.team.mapper.TaskMapper;
import com.teamcollab.team.mapper.TeamMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.mock;

class ProjectServiceTest {

    private ProjectMapper projectMapper;
    private TaskMapper taskMapper;
    private CommentMapper commentMapper;
    private ProjectService projectService;

    @BeforeEach
    void setUp() {
        projectMapper = mock(ProjectMapper.class);
        TeamMapper teamMapper = mock(TeamMapper.class);
        taskMapper = mock(TaskMapper.class);
        commentMapper = mock(CommentMapper.class);
        projectService = new ProjectService(projectMapper, teamMapper, taskMapper, commentMapper);
    }

    @Test
    void deleteRejectsProjectWithNonCompletedTasks() {
        Project project = new Project();
        project.setProjectId(10L);
        Task cancelledTask = new Task();
        cancelledTask.setStatus(4);
        when(projectMapper.selectById(10L)).thenReturn(project);
        when(taskMapper.selectByProjectId(10L)).thenReturn(List.of(cancelledTask));

        assertThrows(BizException.class, () -> projectService.delete(10L));

        verify(commentMapper, never()).deleteByProjectId(10L);
        verify(taskMapper, never()).deleteByProjectId(10L);
        verify(projectMapper, never()).deleteById(10L);
    }

    @Test
    void deleteRemovesCommentsAndCompletedTasksBeforeProject() {
        Project project = new Project();
        project.setProjectId(10L);
        Task completedTask = new Task();
        completedTask.setStatus(3);
        when(projectMapper.selectById(10L)).thenReturn(project);
        when(taskMapper.selectByProjectId(10L)).thenReturn(List.of(completedTask));
        when(projectMapper.deleteById(10L)).thenReturn(1);

        projectService.delete(10L);

        verify(commentMapper).deleteByProjectId(10L);
        verify(taskMapper).deleteByProjectId(10L);
        verify(projectMapper).deleteById(10L);
    }
}
