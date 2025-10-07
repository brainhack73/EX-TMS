package com.api.config;

import javax.persistence.AttributeConverter;
import javax.persistence.Converter;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Converter() // 모든 엔티티에서 자동 적용 가능
public class                           StringToTimestampConverter implements AttributeConverter<String, Timestamp> {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public Timestamp convertToDatabaseColumn(String attribute) {
        if (attribute == null || attribute.isEmpty()) {
            return null;
        }
        return Timestamp.valueOf(LocalDateTime.parse(attribute, FORMATTER));
    }

    @Override
    public String convertToEntityAttribute(Timestamp dbData) {
        if (dbData == null) {
            return null;
        }
        return dbData.toLocalDateTime().format(FORMATTER);
    }
}
