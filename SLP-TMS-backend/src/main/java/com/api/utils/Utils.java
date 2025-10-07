package com.api.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Utils {

    public static String getCustomId(String prefix) {
        // 현재 시간 얻기
        LocalDateTime now = LocalDateTime.now();

        // 포맷 정의 (YYYYMMDDHHMMSSMMM)
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");

        // 포맷에 맞게 현재 시간 형식화
        return prefix == null ? now.format(formatter) : prefix+'-'+now.format(formatter);
    }
}
