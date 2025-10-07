package com.api.framework.controller;

import com.api.dto.AuthRequest;
import com.api.dto.Message;
import com.api.dto.StatusEnum;
import com.api.dto.TokenDTO;
import com.api.framework.dto.*;
import com.api.framework.entity.FwSysPolicy;
import com.api.security.JwtFilter;
import com.api.framework.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.util.*;

@RequiredArgsConstructor
@RestController
public class AuthController {

    Logger logger = LoggerFactory.getLogger(AuthController.class);
    private final AuthService authService;
    private final Environment environment;

    @PostMapping("/login")
    public ResponseEntity<Message> login(@Valid @RequestBody AuthRequest param, HttpServletResponse response) {
        logger.info("login request received for user: {}", param.getUsername());

        Message result = new Message();
        try {
            TokenDTO tokenDto = authService.login(param);

            if (tokenDto == null) {
                logger.warn("Login failed for user: {}", param.getUsername());
                result.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
                result.setMessage("Authentication failed.");
                return new ResponseEntity<>(result, HttpStatus.INTERNAL_SERVER_ERROR);
            }

            result.setData(tokenDto);
            result.setStatus(StatusEnum.OK);
            result.setMessage("Login successful.");

            HttpHeaders httpHeaders = new HttpHeaders();
            httpHeaders.add(HttpHeaders.AUTHORIZATION, "Bearer " + tokenDto.getToken());


            // 환경 프로필 가져오기 (컨트롤러에 선언되어 있다고 가정)
            String[] activeProfiles = environment.getActiveProfiles();
            boolean isLocalProfile = Arrays.asList(activeProfiles).contains("local");

            // secure 값은 운영 환경에선 true, 로컬 환경에선 false
            boolean secureFlag = !isLocalProfile;

            ResponseCookie refreshCookie = ResponseCookie.from("refreshToken", tokenDto.getRefreshToken())
                    .httpOnly(true)
                    .secure(secureFlag) // 운영 환경에선 항상 true
                    .sameSite("Lax") // 또는 "Strict" (보안성 높을수록 Strict, UX는 Lax)
                    .path("/")
//                    .maxAge(7 * 24 * 60 * 60)
                    .maxAge(10800) // 3시간
                    .build();
            response.addHeader(HttpHeaders.SET_COOKIE, refreshCookie.toString());
            return new ResponseEntity<>(result, httpHeaders, HttpStatus.OK);

        } catch (Exception e) {
            logger.error("Unexpected login error for user {}: {}", param.getUsername(), e.getMessage(), e);
            result.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            result.setMessage("Internal server error during login.");
            return new ResponseEntity<>(result, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/refresh")
    public ResponseEntity<Message> refresh(@Valid @RequestBody RefreshTokenRequestDto param) {
        Message result = new Message();
        try {
            String refreshToken = param.getRefreshToken();
            if (refreshToken == null) {
                result.setStatus(StatusEnum.UNAUTHORIZED);
                result.setMessage("No refresh token found");
                return new ResponseEntity<>(result, HttpStatus.UNAUTHORIZED);
            }

            String newAccessToken = authService.refreshAccessToken(refreshToken);
            if (newAccessToken == null) {
                result.setStatus(StatusEnum.UNAUTHORIZED);
                result.setMessage("Invalid or expired refresh token");
                return new ResponseEntity<>(result, HttpStatus.UNAUTHORIZED);
            }

            HttpHeaders httpHeaders = new HttpHeaders();
            httpHeaders.add(JwtFilter.AUTHORIZATION_HEADER, "Bearer " + newAccessToken);

            TokenDTO tokenDto = new TokenDTO();
            tokenDto.setToken(newAccessToken);
            result.setData(tokenDto);
            result.setStatus(StatusEnum.OK);
            result.setMessage("Success");

            return new ResponseEntity<>(result, httpHeaders, HttpStatus.OK);

        } catch (Exception e) {
            result.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            result.setMessage("Unexpected error during token refresh");
            logger.error("Token refresh error: {}", e.getMessage(), e);
            return new ResponseEntity<>(result, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/validate")
    public ResponseEntity<Map<String, Boolean>> validateToken(@Valid @RequestBody TokenValidateRequestDto param) {
        return ResponseEntity.ok(Collections.singletonMap("valid", true));
    }

    @PostMapping("/passwd/check")
    public ResponseEntity<Message> passwordCheck(@Valid @RequestBody AuthRequest param, HttpServletResponse response) {
        logger.info("Password check for user: {}", param.getUsername());
        Message result = new Message();
        try {
            String msg = authService.passwdCheck(param);
            if (!"PASS".equals(msg)) {
                logger.warn("Password check failed for user: {}", param.getUsername());
                result.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
                result.setMessage("Password check failed");
                return new ResponseEntity<>(result, HttpStatus.INTERNAL_SERVER_ERROR);
            }

            result.setStatus(StatusEnum.OK);
            result.setMessage("Success");
            result.setData("");
            return new ResponseEntity<>(result, HttpStatus.OK);
        } catch (Exception e) {
            logger.error("Password check error: {}", e.getMessage(), e);
            result.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            result.setMessage("Unexpected error during password check");
            return new ResponseEntity<>(result, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/policy/logincnt")
    public ResponseEntity<Object> policyLoginCnt(@Valid @RequestBody AuthRequest param) {
        Message result = new Message();

        result.setStatus(StatusEnum.OK);
        try{
            int cnt = authService.policyLoginCnt(param);
            result.setData(cnt);
            return new ResponseEntity<>(result, HttpStatus.OK);
        }catch (Exception e){
            logger.error("Policy list get error: {}", e.getMessage(), e);
            result.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            result.setMessage("Policy list get error");
            return new ResponseEntity<>(result, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/policy/list")
    public ResponseEntity<Object> policylist() {
        Message result = new Message();

        result.setStatus(StatusEnum.OK);
        try{
            FwSysPolicy list = authService.policylist();
            result.setData(list);
            return new ResponseEntity<>(result, HttpStatus.OK);
        }catch (Exception e){
            logger.error("Policy list get error: {}", e.getMessage(), e);
            result.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            result.setMessage("Policy list get error");
            return new ResponseEntity<>(result, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/policy/save")
    public ResponseEntity<Object> savePolicy(@Valid @RequestBody FwSysPolicyDto dto, Authentication auth) {
        Message message = new Message();
        try {
            HashMap<String,Object> result = authService.savePolicy(dto, auth);
            message.setData(result.get("data"));
            message.setStatus(StatusEnum.OK);
            message.setMessage(result.get("message").toString());
            return new ResponseEntity<>(message, HttpStatus.OK);
        } catch (Exception e) {
            logger.error("Policy save error", e);
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage("암호화 정책 저장 중 오류가 발생했습니다.");
            return new ResponseEntity<>(message, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
