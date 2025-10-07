package com.api.framework.service;

import com.api.dto.AuthRequest;
import com.api.dto.TokenDTO;
import com.api.framework.dto.FwSysPolicyDto;
import com.api.framework.entity.FwSysPolicy;
import com.api.framework.entity.FwUser;
import com.api.framework.mapper.UserMapper;
import com.api.framework.repository.FwSysPolicyRepository;
import com.api.framework.repository.FwUserRepository;
import com.api.security.CustomAuthenticationManager;
import com.api.security.TokenProvider;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.time.Instant;
import java.util.HashMap;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final TokenProvider tokenProvider;
    private final CustomAuthenticationManager authenticationManager;
    private final UserService userService;
    private final FwUserRepository fwUserRepository;
    private final FwSysPolicyRepository fwSysPolicyRepository;

    @Autowired
    UserMapper mapper;


    Logger logger = LoggerFactory.getLogger(AuthService.class);

    public TokenDTO login(AuthRequest user) {
        TokenDTO tokenDto = new TokenDTO();

        try {
            // 사용자 상태 체크 (Active인지 확인)
            FwUser fwUser = userService.findByUserId(user.getUsername());
            if (fwUser != null && !userService.isUserActive(user.getUsername(), fwUser.getHouseCd())) {
                logger.info("사용자 계정이 비활성화되어 있습니다. 사용자: {}", user.getUsername());
                return null;
            }
            
            UsernamePasswordAuthenticationToken authenticationToken =
                    new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword());
            Authentication authentication = authenticationManager.authenticate(authenticationToken);

            String token = tokenProvider.createToken(authentication);
            String refreshToken = tokenProvider.createRefreshToken(authentication);

            if (token != null) { // 토큰 업데이트
                FwUser updatedUser = userService.updateTokenAndRefToken(user.getUsername(), token, refreshToken);

                if (updatedUser != null) { // 🔐 null 체크 추가
                    tokenDto.setToken(token);
                    tokenDto.setRefreshToken(refreshToken);
                    tokenDto.setSiteId(updatedUser.getSiteId());
                    mapper.updateLoginCntInit(user.getUsername());
                } else {
                    logger.warn("fwUser가 null입니다. 로그인 처리 중단");
                    return null;
                }
            }
        } catch (BadCredentialsException e) {
            logger.info("아이디 또는 비밀번호가 올바르지 않습니다.");
            mapper.updateLoginCnt(user.getUsername());

            return null;
        } catch (DisabledException e) {
            logger.info("계정이 비활성화되었습니다.");
            return null;
        } catch (Exception e) {
            logger.info("로그인 중 오류가 발생했습니다.");
            return null;
        }

        return tokenDto;
    }




    @Transactional
    public String refreshAccessToken(String refreshToken) {
        if (!tokenProvider.validateRefreshToken(refreshToken)) {
            //throw new IllegalArgumentException("Invalid refresh token");
            logger.info("Invalid refresh token");
            return null;
        }
        Authentication auth = tokenProvider.getRefreshTokenAuthentication(refreshToken);
        String token = null;
        try{
            token = tokenProvider.createToken(auth);
            auth.getPrincipal();
            FwUser user = fwUserRepository.findByReToken(refreshToken);
            user.setToken(token);
        } catch (Exception e) {
            return null;
        }
        return token;
    }

    public String passwdCheck(AuthRequest user) {

        try {
            UsernamePasswordAuthenticationToken authenticationToken =
                    new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword());
            Authentication authentication = authenticationManager.authenticate(authenticationToken);

        } catch (BadCredentialsException e) {
            logger.info("아이디 또는 비밀번호가 올바르지 않습니다.");
            return "FAIL";
        } catch (DisabledException e) {
            logger.info("계정이 비활성화되었습니다.");
            return "ERROR";
        } catch (Exception e) {
            logger.info("로그인 중 오류가 발생했습니다.");
            return "ERROR";
        }

        return "PASS";
    }


    public int policyLoginCnt(AuthRequest user) {
        // 리스트가 비어있지 않은지 확인한 후 첫 번째 항목 반환
        FwUser userInfo = fwUserRepository.findByUserId(user.getUsername());
        return userInfo.getLoginCnt();
    }

    public FwSysPolicy policylist() {
        // 리스트가 비어있지 않은지 확인한 후 첫 번째 항목 반환
        List<FwSysPolicy> policies = fwSysPolicyRepository.findAll();
        if (!policies.isEmpty()) {
            return policies.get(0);
        }else{
            return null;
        }
    }

    public HashMap<String,Object> savePolicy(FwSysPolicyDto dto, Authentication auth){

        HashMap<String,Object> result = new HashMap<>();
        try {
            FwSysPolicy entity = new FwSysPolicy();
            BeanUtils.copyProperties(dto, entity);
            entity.setLstChgUsrId(auth.getName());
            entity.setLstChgDttm(Instant.now());
            fwSysPolicyRepository.save(entity);
            result.put("data" , 1);
            result.put("message" , "SUCCESS");
        } catch (Exception e) {
            result.put("data" , 0);
            result.put("message" , "FAIL");
        }
        return result;
    }


}