package com.teamcollab.team.mapper;

import com.teamcollab.team.entity.Comment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CommentMapper {
    int insert(Comment comment);
    int updateById(Comment comment);
    int deleteById(@Param("commentId") Long commentId);
    int deleteByProjectId(@Param("projectId") Long projectId);
    Comment selectById(@Param("commentId") Long commentId);
    List<Comment> selectByTaskId(@Param("taskId") Long taskId);
}
