package com.teamcollab.team.service;

import com.teamcollab.common.BizException;
import com.teamcollab.team.dto.TaskStatusRequest;
import com.teamcollab.team.entity.Project;
import com.teamcollab.team.entity.Task;
import com.teamcollab.team.mapper.ProjectMapper;
import com.teamcollab.team.mapper.TaskMapper;
import com.teamcollab.team.vo.TaskVO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class TaskServiceTest {

    private TaskMapper taskMapper;
    private ProjectMapper projectMapper;
    private TaskService taskService;

    @BeforeEach
    void setUp() {
        taskMapper = mock(TaskMapper.class);
        projectMapper = mock(ProjectMapper.class);
        taskService = new TaskService(taskMapper, projectMapper);
    }

    @Test
    void boardGroupsTasksIntoThreeStatusesAndExcludesCancelledTasks() {
        Project project = new Project();
        project.setProjectId(8L);
        project.setProjectName("项目A");
        when(projectMapper.selectById(8L)).thenReturn(project);
        when(taskMapper.selectBoardTasksByProjectId(8L)).thenReturn(List.of(
                boardTask(1L, 1),
                boardTask(2L, 2),
                boardTask(3L, 3),
                boardTask(4L, 4)
        ));

        var board = taskService.getBoard(8L);

        assertEquals(8L, board.getProjectId());
        assertEquals("项目A", board.getProjectName());
        assertEquals(List.of(1L), board.getTodo().stream().map(TaskVO::getTaskId).toList());
        assertEquals(List.of(2L), board.getInProgress().stream().map(TaskVO::getTaskId).toList());
        assertEquals(List.of(3L), board.getCompleted().stream().map(TaskVO::getTaskId).toList());
    }

    @Test
    void updateStatusPersistsNewStatusAndReturnsTaskDetails() {
        Task task = new Task();
        task.setTaskId(5L);
        task.setStatus(1);
        TaskStatusRequest request = new TaskStatusRequest();
        request.setStatus(2);
        TaskVO updatedTask = boardTask(5L, 2);
        when(taskMapper.selectById(5L)).thenReturn(task);
        when(taskMapper.updateStatusById(5L, 2)).thenReturn(1);
        when(taskMapper.selectBoardTaskById(5L)).thenReturn(updatedTask);

        TaskVO result = taskService.updateStatus(5L, request);

        assertEquals(2, result.getStatus());
        verify(taskMapper).updateStatusById(5L, 2);
    }

    @Test
    void updateStatusRejectsCancelledColumnStatus() {
        Task task = new Task();
        task.setTaskId(5L);
        task.setStatus(1);
        TaskStatusRequest request = new TaskStatusRequest();
        request.setStatus(4);
        when(taskMapper.selectById(5L)).thenReturn(task);

        assertThrows(BizException.class, () -> taskService.updateStatus(5L, request));

        verify(taskMapper, never()).updateStatusById(5L, 4);
    }

    private TaskVO boardTask(Long taskId, int status) {
        TaskVO task = new TaskVO();
        task.setTaskId(taskId);
        task.setStatus(status);
        return task;
    }
}
