package com.api.framework.controller;

import com.api.framework.service.MailService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/mail")
public class MailTestController {

    private final MailService mailService;

    @GetMapping("/send")
    public ResponseEntity<String> sendTestMail(@RequestParam String to) {
        String subject = "Spring Boot 메일 테스트";
        String text = "이 메일은 Spring Boot 애플리케이션에서 보낸 테스트 메일입니다.";

        mailService.sendMail(to, subject, text);

        return ResponseEntity.ok("메일이 성공적으로 전송되었습니다.");
    }
}
