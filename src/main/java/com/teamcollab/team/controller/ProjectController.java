package com.teamcollab.team.controller;

import com.teamcollab.common.R;
import com.teamcollab.security.RequirePermission;
import com.teamcollab.team.dto.ProjectRequest;
import com.teamcollab.team.entity.Project;
import com.teamcollab.team.service.ProjectService;
import com.teamcollab.user.constant.PermCodes;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/auth/api/project")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping("/{id}")
    @RequirePermission(PermCodes.PROJECT_READ)
    public R<List<Project>> listByTeam(@PathVariable Long id) {
        return R.ok(projectService.listByTeamId(id));
    }

    @PostMapping
    @RequirePermission(PermCodes.PROJECT_WRITE)
    public R<Project> create(@Valid @RequestBody ProjectRequest request) {
        return R.ok(projectService.create(request));
    }

    @PutMapping("/{id}")
    @RequirePermission(PermCodes.PROJECT_UPDATE)
    public R<Project> update(@PathVariable Long id, @Valid @RequestBody ProjectRequest request) {
        return R.ok(projectService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @RequirePermission(PermCodes.PROJECT_DELETE)
    public R<Void> delete(@PathVariable Long id) {
        projectService.delete(id);
        return R.ok();
    }
}
