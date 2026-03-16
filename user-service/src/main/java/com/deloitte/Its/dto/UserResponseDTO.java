package com.deloitte.Its.dto;

public record UserResponseDTO(
        Long userId,
        String name,
        String email,
        String profile,
        Integer role,
        String message
) {}