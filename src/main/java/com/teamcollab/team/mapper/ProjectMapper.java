package com.teamcollab.team.mapper;

import com.teamcollab.team.entity.Project;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ProjectMapper {
    int insert(Project project);
    int updateById(Project project);
    int deleteById(@Param("projectId") Long projectId);
    Project selectById(@Param("projectId") Long projectId);
    // 根据团队ID查询项目列表
    List<Project> selectByTeamId(@Param("teamId") Long teamId);
}
