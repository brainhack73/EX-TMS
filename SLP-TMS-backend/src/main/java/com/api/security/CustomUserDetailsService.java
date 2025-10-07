package com.api.security;


import com.api.framework.entity.FwUser;
import com.api.framework.repository.FwUserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final FwUserRepository userRepository;

    public CustomUserDetailsService(FwUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        FwUser user = userRepository.findByUserId(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found with username: " + username);
        }

        // roles를 제공하지 않고 빈 권한 리스트를 사용합니다.
        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUserId())
                .password(user.getPwd())
                .authorities(new ArrayList<>()) // 빈 권한 리스트
                .build();
    }
}