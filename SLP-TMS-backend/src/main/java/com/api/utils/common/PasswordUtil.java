package com.api.utils.common;

import java.security.SecureRandom;

public class PasswordUtil {

    private static final String CHAR_LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String CHAR_UPPER = CHAR_LOWER.toUpperCase();
    private static final String NUMBER = "0123456789";
    private static final String SPECIAL_CHARS = "!@#$%^&*";
    private static final String ALL_ALLOWED = CHAR_LOWER + CHAR_UPPER + NUMBER + SPECIAL_CHARS;

    private static final SecureRandom random = new SecureRandom();

    public static String generateTempPassword(int length) {
        if (length < 8) {
            throw new IllegalArgumentException("비밀번호 길이는 최소 8자리 이상이어야 합니다.");
        }

        StringBuilder sb = new StringBuilder(length);

        // 반드시 하나씩 포함되도록 설정
        sb.append(CHAR_LOWER.charAt(random.nextInt(CHAR_LOWER.length())));
        sb.append(CHAR_UPPER.charAt(random.nextInt(CHAR_UPPER.length())));
        sb.append(NUMBER.charAt(random.nextInt(NUMBER.length())));
        sb.append(SPECIAL_CHARS.charAt(random.nextInt(SPECIAL_CHARS.length())));

        // 나머지 랜덤 채우기
        for (int i = 4; i < length; i++) {
            sb.append(ALL_ALLOWED.charAt(random.nextInt(ALL_ALLOWED.length())));
        }

        // 문자열 섞기(보안 강화)
        return shuffleString(sb.toString());
    }

    private static String shuffleString(String input) {
        char[] chars = input.toCharArray();
        for (int i = chars.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            char temp = chars[i];
            chars[i] = chars[j];
            chars[j] = temp;
        }
        return new String(chars);
    }
}
