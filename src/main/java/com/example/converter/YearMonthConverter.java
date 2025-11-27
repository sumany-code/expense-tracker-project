package com.example.converter;

import jakarta.persistence.AttributeConverter;

import java.time.YearMonth;

public class YearMonthConverter implements AttributeConverter<YearMonth, String> {
    @Override
    public String convertToDatabaseColumn(YearMonth attribute) {
        return (attribute == null ? null : attribute.toString()); // "2025-11"
    }

    @Override
    public YearMonth convertToEntityAttribute(String dbData) {
        return (dbData == null ? null : YearMonth.parse(dbData));
    }
}
