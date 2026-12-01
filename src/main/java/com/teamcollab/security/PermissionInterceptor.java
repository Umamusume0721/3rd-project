package com.teamcollab.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.teamcollab.common.ErrorCode;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import static com.teamcollab.security.TokenUtils.reject;

@Component
public class PermissionInterceptor implements HandlerInterceptor {
    private final DemoPermissionService permissionService;

    public PermissionInterceptor(DemoPermissionService permissionService, ObjectMapper objectMapper) {
        this.permissionService = permissionService;
    }
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception{
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }
        if(!(handler instanceof HandlerMethod)){
            return true;
        }
        RequirePermission required = ((HandlerMethod) handler)
                .getMethodAnnotation(RequirePermission.class);
        if(required == null){
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }
        Object userIdValue = request.getAttribute(AuthInterceptor.USER_ID_ATTRIBUTE);
        if (!(userIdValue instanceof Long)
                || !permissionService.hasPermission((Long) userIdValue, required.value())) {
            reject(response, ErrorCode.FORBIDDEN, 403);
            return false;
        }
        return true;
    }
}
