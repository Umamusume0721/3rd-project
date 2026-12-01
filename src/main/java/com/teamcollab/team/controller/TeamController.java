package com.teamcollab.team.controller;

import com.teamcollab.common.R;
import com.teamcollab.security.RequirePermission;
import com.teamcollab.team.dto.TeamRequest;
import com.teamcollab.team.entity.Team;
import com.teamcollab.team.service.TeamService;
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
@RequestMapping("/auth/api/team")
public class TeamController {

    private final TeamService teamService;

    public TeamController(TeamService teamService) {
        this.teamService = teamService;
    }

    @GetMapping
    @RequirePermission(PermCodes.TEAM_READ)
    public R<List<Team>> list() {
        return R.ok(teamService.listAll());
    }

    @PostMapping
    @RequirePermission(PermCodes.TEAM_WRITE)
    public R<Team> create(@Valid @RequestBody TeamRequest request) {
        return R.ok(teamService.create(request));
    }

    @PutMapping("/{id}")
    @RequirePermission(PermCodes.TEAM_UPDATE)
    public R<Team> update(@PathVariable Long id, @Valid @RequestBody TeamRequest request) {
        return R.ok(teamService.update(id, request));
    }
}
