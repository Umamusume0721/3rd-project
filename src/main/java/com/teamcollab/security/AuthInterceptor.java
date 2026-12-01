package com.teamcollab.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.teamcollab.common.ErrorCode;
import com.teamcollab.common.R;
import com.teamcollab.user.service.PermissionService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

import static com.teamcollab.security.TokenUtils.reject;

@Component
public class AuthInterceptor implements HandlerInterceptor {
    public static final String USER_ID_ATTRIBUTE =
            AuthInterceptor.class.getName() + ".userId";

    private static final String HEADER = "Authorization";
    private static final String BEARER = "Bearer ";

    private final JwtUtil jwtUtil;
    private final TokenBlacklist tokenBlacklist;
    private final PermissionService permissionService;

    public AuthInterceptor(JwtUtil jwtUtil, TokenBlacklist tokenBlacklist,
                           PermissionService permissionService, ObjectMapper objectMapper) {
        this.jwtUtil = jwtUtil;
        this.tokenBlacklist = tokenBlacklist;
        this.permissionService = permissionService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {

        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        String token = TokenUtils.resolveToken(request);
        if (token == null) {
            reject(response, ErrorCode.UNAUTHORIZED, 401);
            return false;
        }

        Claims claims;
        try {
            claims = jwtUtil.parse(token);
        } catch (ExpiredJwtException e) {
            reject(response, ErrorCode.TOKEN_EXPIRED, 401);
            return false;
        } catch (Exception e) {
            reject(response, ErrorCode.UNAUTHORIZED, 401);
            return false;
        }

        if (tokenBlacklist.contains(claims.getId())) {
            reject(response, ErrorCode.TOKEN_EXPIRED, 401);
            return false;
        }

        Long userId = Long.valueOf(claims.getSubject());
        String account = claims.get("account", String.class);
        String nickname = claims.get("nickname", String.class);

        List<String> roleCodes = permissionService.getRoleCodes(userId);
        Set<String> permCodes = permissionService.getPermCodes(userId);
        boolean superAdmin = roleCodes.contains("SUPER_ADMIN");

        LoginUser loginUser = new LoginUser(userId, account, nickname, roleCodes, permCodes, superAdmin);
        UserContext.set(loginUser);
        request.setAttribute(USER_ID_ATTRIBUTE, userId);

        if (handler instanceof HandlerMethod) {
            HandlerMethod method = (HandlerMethod) handler;
            RequirePermission required = method.getMethodAnnotation(RequirePermission.class);
            if (required == null) {
                required = method.getBeanType().getAnnotation(RequirePermission.class);
            }
            if (required != null && !TokenUtils.hasAnyPermission(loginUser, new String[]{required.value()})) {
                reject(response, ErrorCode.FORBIDDEN, 403);
                return false;
            }
        }
        return true;
    }
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                                Object handler, Exception ex) {

        UserContext.clear();
    }
}
