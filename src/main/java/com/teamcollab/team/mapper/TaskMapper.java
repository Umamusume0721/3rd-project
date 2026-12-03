package com.teamcollab.team.mapper;

import com.teamcollab.team.entity.Task;
import com.teamcollab.team.vo.TaskVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TaskMapper {
    int insert(Task task);
    int updateById(Task task);
    int deleteById(@Param("taskId") Long taskId);
    int deleteByProjectId(@Param("projectId") Long projectId);
    Task selectById(@Param("taskId") Long taskId);
    List<Task> selectByProjectId(@Param("projectId") Long projectId);
    int updateStatusById(@Param("taskId") Long taskId, @Param("status") Integer status);
    List<TaskVO> selectBoardTasksByProjectId(@Param("projectId") Long projectId);
    TaskVO selectBoardTaskById(@Param("taskId") Long taskId);
}
