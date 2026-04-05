package com.internship.exception;

import lombok.Getter;

@Getter
public enum ErrorCode {

    // 通用错误
    SUCCESS(200, "操作成功"),
    BAD_REQUEST(400, "请求参数错误"),
    UNAUTHORIZED(401, "未授权"),
    FORBIDDEN(403, "无权限访问"),
    NOT_FOUND(404, "资源不存在"),
    INTERNAL_SERVER_ERROR(500, "服务器内部错误"),

    // 业务错误码范围 1000-1999 用户相关
    USER_NOT_FOUND(1001, "用户不存在"),
    USER_DISABLED(1002, "用户已被禁用"),
    USERNAME_EXISTS(1003, "用户名已存在"),
    PASSWORD_ERROR(1004, "密码错误"),
    INVALID_TOKEN(1005, "无效的令牌"),
    TOKEN_EXPIRED(1006, "令牌已过期"),

    // 2000-2999 实习相关
    INTERNSHIP_NOT_FOUND(2001, "实习信息不存在"),
    INTERNSHIP_ALREADY_EXISTS(2002, "实习信息已存在"),
    INTERNSHIP_STATUS_ERROR(2003, "实习状态错误"),

    // 3000-3999 材料相关
    MATERIAL_NOT_FOUND(3001, "材料不存在"),
    MATERIAL_ALREADY_SUBMITTED(3002, "材料已提交"),

    // 4000-4999 日志/周报相关
    LOG_NOT_FOUND(4001, "日志不存在"),
    REPORT_NOT_FOUND(4002, "周报不存在"),

    // 5000-5999 岗位/企业相关
    JOB_NOT_FOUND(5001, "岗位不存在"),
    ENTERPRISE_NOT_FOUND(5002, "企业不存在"),
    ENTERPRISE_PENDING(5003, "企业资质待审核"),
    ENTERPRISE_REJECTED(5004, "企业资质审核未通过"),

    // 6000-6999 权限相关
    NO_PERMISSION(6001, "无操作权限"),

    // 7000-7999 文件相关
    FILE_UPLOAD_ERROR(7001, "文件上传失败"),
    FILE_DELETE_ERROR(7002, "文件删除失败");

    private final int code;
    private final String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
}