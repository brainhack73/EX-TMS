package com.api.utils.common;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.regex.Pattern;

public class ValidationChecker {

    // 점검 패턴 정의
    private static final Pattern[] CONTROLLER_PATTERNS = {
            Pattern.compile("@PostMapping|@GetMapping|@PutMapping|@DeleteMapping"), // API 메서드
            Pattern.compile("@RequestBody|@RequestParam"),                          // 파라미터 바인딩
    };

    private static final Pattern VALID_PATTERN = Pattern.compile("@Valid|@Validated");
    private static final Pattern DTO_VALIDATION_PATTERN = Pattern.compile(
            "@NotBlank|@NotNull|@Size|@Pattern|@Min|@Max|@Positive|@Email"
    );

    public static void main(String[] args) throws IOException {
        File projectDir = new File("src/main"); // Spring Boot 프로젝트 경로
        checkFiles(projectDir);
    }

    private static void checkFiles(File dir) throws IOException {
        if (dir.isDirectory()) {
            for (File file : dir.listFiles()) {
                checkFiles(file);
            }
        } else if (dir.getName().endsWith(".java")) {
            List<String> lines = Files.readAllLines(dir.toPath());

            boolean isController = false;
            boolean isApiMethod = false;
            boolean hasValid = false;

            for (int i = 0; i < lines.size(); i++) {
                String line = lines.get(i).trim();

                // Controller 클래스 여부 탐지
                if (line.contains("@RestController") || line.contains("@Controller")) {
                    isController = true;
                }

                // API 메서드 시작(@PostMapping 등) 탐지
                if (isController && matchesAny(line, CONTROLLER_PATTERNS)) {
                    isApiMethod = true;
                    hasValid = false; // 메서드 시작 시 초기화
                }

                // @Valid 감지
                if (VALID_PATTERN.matcher(line).find()) {
                    hasValid = true;
                }

                // 메서드 선언(public ...) 감지 시 검사 후 초기화
                if (isApiMethod && line.startsWith("public")) {
                    if (!hasValid) {
                        System.out.println("[경고] " + dir.getPath() + " (Line " + (i + 1) + "): " +
                                "API 메서드에서 @Valid 미사용 가능성: " + line);
                    }
                    isApiMethod = false;
                    hasValid = false;
                }

                // DTO 검증 어노테이션 누락 점검
                if (line.contains("class") && dir.getName().endsWith("Request.java")) {
                    checkDtoValidation(dir, lines);
                }
            }
        }
    }


    private static void checkDtoValidation(File file, List<String> lines) {
        boolean hasValidation = false;
        for (String line : lines) {
            if (DTO_VALIDATION_PATTERN.matcher(line).find()) {
                hasValidation = true;
                break;
            }
        }
        if (!hasValidation) {
            System.out.println("[경고] " + file.getPath() + ": DTO 검증 어노테이션 누락 가능성");
        }
    }

    private static boolean matchesAny(String line, Pattern[] patterns) {
        for (Pattern p : patterns) {
            if (p.matcher(line).find()) {
                return true;
            }
        }
        return false;
    }
}
