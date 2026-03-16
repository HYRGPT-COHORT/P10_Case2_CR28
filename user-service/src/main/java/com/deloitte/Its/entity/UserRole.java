package com.deloitte.Its.entity;

public enum UserRole {
    PROJECT_OWNER(0),
    ASSIGNEE(1);

    private final int code;

    UserRole(int code) { this.code = code; }
;
    public int code() { return code; }

    public static UserRole fromCode(Integer code) {
        if (code == null) throw new IllegalArgumentException("role is required");
        return switch (code) {
            case 0 -> PROJECT_OWNER;
            case 1 -> ASSIGNEE;
            default -> throw new IllegalArgumentException("Invalid role: " + code + " (use 0 or 1)");
        };
    }
}