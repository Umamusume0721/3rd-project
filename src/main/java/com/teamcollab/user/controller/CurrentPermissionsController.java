package com.teamcollab.user.controller;

import com.teamcollab.common.R;
import com.teamcollab.security.RequirePermission;
import com.teamcollab.security.UserContext;
import com.teamcollab.user.constant.PermCodes;
import com.teamcollab.user.service.PermissionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

@RestController
@RequestMapping("/auth/api")
public class CurrentPermissionsController {

    private final PermissionService permissionService;

    public CurrentPermissionsController(PermissionService permissionService) {
        this.permissionService = permissionService;
    }

    @GetMapping("/permissions")
    @RequirePermission(PermCodes.DASHBOARD_VIEW)
    public R<List<String>> currentPermissions() {
        List<String> permissions = new ArrayList<>(
                new TreeSet<>(permissionService.getPermCodes(UserContext.getUserId())));
        return R.ok(permissions);
    }
}
