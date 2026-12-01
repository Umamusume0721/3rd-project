package com.teamcollab.team.mapper;

import com.teamcollab.team.entity.Team;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TeamMapper {
    int insert(Team team);
    int updateById(Team team);
    int deleteById(@Param("teamId") Long teamId);
    Team selectById(@Param("teamId") Long teamId);
    List<Team> selectAll();
}
