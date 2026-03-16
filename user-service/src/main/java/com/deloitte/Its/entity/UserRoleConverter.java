package com.deloitte.Its.entity;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class UserRoleConverter implements AttributeConverter<UserRole, Integer> {

    @Override
    public Integer convertToDatabaseColumn(UserRole role) {
        return role == null ? null : role.code();
    }

    @Override
    public UserRole convertToEntityAttribute(Integer dbValue) {
        return dbValue == null ? null : UserRole.fromCode(dbValue);
    }
}