package com.api.utils.common;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.regex.Pattern;

public class XmlInjectionChecker {
    // 취약 가능 패턴 정의
    private static final Pattern[] DANGEROUS_PATTERNS = {
            Pattern.compile("DocumentBuilderFactory\\.newInstance\\("),   // XXE 기본 설정 미적용
            Pattern.compile("SAXParserFactory\\.newInstance\\("),         // XXE 기본 설정 미적용
            Pattern.compile("TransformerFactory\\.newInstance\\("),       // XXE 기본 설정 미적용
            Pattern.compile("compile\\s*\\(\\s*\".*\\+.*\"")              // XPath 쿼리 문자열 결합
    };

    public static void main(String[] args) throws IOException {
        File projectDir = new File("src/main"); // Spring Boot 프로젝트 경로
        checkFiles(projectDir);
    }

    private static void checkFiles(File dir) throws IOException {
        if (dir.isDirectory()) {
            for (File file : dir.listFiles()) {
                checkFiles(file);
            }
        } else if (dir.getName().endsWith(".java") || dir.getName().endsWith(".xml")) {
            List<String> lines = Files.readAllLines(dir.toPath());
            for (int i = 0; i < lines.size(); i++) {
                String line = lines.get(i);
                for (Pattern pattern : DANGEROUS_PATTERNS) {
                    if (pattern.matcher(line).find()) {
                        System.out.println("[경고] " + dir.getPath() + " (Line " + (i + 1) + "): " + line.trim());
                    }
                }
            }
        }
    }
}