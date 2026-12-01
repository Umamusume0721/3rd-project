package com.teamcollab.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.teamcollab.common.ErrorCode;
import com.teamcollab.common.R;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class TokenUtils {
    private static final ObjectMapper objectMapper = new ObjectMapper();


    static boolean hasAnyPermission(LoginUser loginUser, String[] codes) {
        if (codes == null || codes.length == 0) {
            return true;
        }
        return Arrays.stream(codes).anyMatch(loginUser::hasPermission);
    }
    public static String resolveToken(HttpServletRequest request){
        String header = request.getHeader(SecurityConstants.HEADER);
        if(header == null || header.isBlank()){
            return null;
        }
        if(header.startsWith(SecurityConstants.BEARER)){
            String token = header.substring(SecurityConstants.BEARER.length()).trim();
            return token.isEmpty() ? null : token;
        }
        return header.trim();
    }

    static void reject(HttpServletResponse response, ErrorCode errorCode, int httpStatus) throws IOException {
        response.setStatus(httpStatus);
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.getWriter().write(objectMapper.writeValueAsString(R.fail(errorCode)));
    }
}
