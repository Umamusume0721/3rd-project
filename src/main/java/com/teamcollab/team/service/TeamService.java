package com.teamcollab.team.service;

import com.teamcollab.common.BizException;
import com.teamcollab.common.ErrorCode;
import com.teamcollab.team.dto.TeamRequest;
import com.teamcollab.team.entity.Team;
import com.teamcollab.team.mapper.TeamMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeamService {

    private final TeamMapper teamMapper;

    public TeamService(TeamMapper teamMapper) {
        this.teamMapper = teamMapper;
    }

    public List<Team> listAll() {
        return teamMapper.selectAll();
    }

    public Team create(TeamRequest request) {
        Team team = new Team();
        team.setTeamName(request.getTeamName().trim());
        team.setSortOrder(request.getSortOrder() == null ? 0 : request.getSortOrder());
        team.setLeaderId(request.getLeaderId());
        if (teamMapper.insert(team) != 1) {
            throw new BizException(ErrorCode.SERVER_ERROR, "团队创建失败");
        }
        return team;
    }

    public Team update(Long teamId, TeamRequest request) {
        Team team = requireTeam(teamId);
        team.setTeamName(request.getTeamName().trim());
        if (request.getSortOrder() != null) {
            team.setSortOrder(request.getSortOrder());
        }
        if (request.getLeaderId() != null) {
            team.setLeaderId(request.getLeaderId());
        }
        if (teamMapper.updateById(team) != 1) {
            throw new BizException(ErrorCode.NOT_FOUND, "团队不存在");
        }
        return requireTeam(teamId);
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
