package com.teamcollab.security;

import com.teamcollab.user.mapper.PermissionMapper;
import org.springframework.stereotype.Service;

import java.util.LinkedHashSet;
import java.util.Set;

@Service
public class DemoPermissionService {
    private final PermissionMapper permissionMapper;
    public DemoPermissionService(PermissionMapper permissionMapper) {
        this.permissionMapper = permissionMapper;
    }
    public Set<String> findPermissionsByUserId(long userId){
        return new LinkedHashSet<>(
                permissionMapper.selectPermCodesByUserId(userId));
    }
    public boolean hasPermission(long userId, String permission){
        return findPermissionsByUserId(userId).contains(permission);
    }
}
