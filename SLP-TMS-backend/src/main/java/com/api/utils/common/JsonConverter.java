package com.api.utils.common;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import springfox.documentation.spring.web.json.Json;

import javax.persistence.AttributeConverter;
import javax.persistence.Converter;

@Converter
public class JsonConverter implements AttributeConverter<Json, String> {

    @Override
    public String convertToDatabaseColumn(Json json) {
        // Json 객체를 실제 JSON 문자열로 변환
        return json != null ? json.toString() : null;
    }

    @Override
    public Json convertToEntityAttribute(String dbData) {
        // DB에서 읽은 JSON 문자열을 Json 객체로 변환
        return dbData != null ? new Json(dbData) : null;
    }
}
