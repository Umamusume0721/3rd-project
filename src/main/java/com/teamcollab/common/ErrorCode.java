package com.teamcollab.common;

public enum ErrorCode {

    SUCCESS(200, "success"),

    PARAM_ERROR(400, "参数错误或业务限制"),

    UNAUTHORIZED(401, "未登录或未携带 Token"),
    TOKEN_EXPIRED(401, "Token 已失效，请重新登录"),
    ACCOUNT_OR_PWD_ERROR(401, "账号或密码错误"),
    ACCOUNT_DISABLED(401, "账号已被禁用"),

    FORBIDDEN(403, "无权限访问"),
    NOT_FOUND(400, "资源不存在"),

    CONFLICT(400, "操作冲突：请先处理关联数据"),
    SERVER_ERROR(50000, "服务器内部错误");

    private final int code;
    private final String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
