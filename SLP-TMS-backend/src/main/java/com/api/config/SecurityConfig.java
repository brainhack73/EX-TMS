package com.api.config;

import com.api.security.CustomAuthenticationManager;
import com.api.security.CustomAuthenticationProvider;
import com.api.security.JwtAccessDeniedHandler;
import com.api.security.JwtAuthenticationEntryPoint;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;
import org.springframework.web.filter.ForwardedHeaderFilter;

import java.util.Arrays;

@EnableWebSecurity
@RequiredArgsConstructor
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
    private final JwtAccessDeniedHandler jwtAccessDeniedHandler;
    private final JwtSecurityConfig jwtSecurityConfig;
    private final UserDetailsService userDetailsService;
    private final PasswordEncoder passwordEncoder;
    private final Environment environment;

    @Bean
    public CustomAuthenticationManager customAuthenticationManager() {
        CustomAuthenticationProvider customAuthenticationProvider = new CustomAuthenticationProvider(userDetailsService, passwordEncoder);
        return new CustomAuthenticationManager(customAuthenticationProvider);
    }


    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    FilterRegistrationBean<ForwardedHeaderFilter> forwarded() {
        var bean = new FilterRegistrationBean<>(new ForwardedHeaderFilter());
        bean.setOrder(0);
        return bean;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        return httpSecurity
                .csrf().disable()
                .cors().and()  // CORS 필터 적용
                .headers().frameOptions().disable().and()
                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS).and()
                .authorizeRequests()
                .antMatchers("/swagger-ui/index.html/**").permitAll()
                .antMatchers("/swagger*/**").permitAll()
                .antMatchers("/v2/api-docs").permitAll()
                .antMatchers("/login").permitAll()
                .antMatchers("/actuator/health").permitAll()
                .antMatchers("/policy/list").permitAll()
                .antMatchers("/policy/logincnt").permitAll()
                .antMatchers("/company").permitAll()
                .antMatchers("/bot/login").permitAll()
                .antMatchers("/user/check/id").permitAll()
                .antMatchers("/user/check").permitAll()
                .antMatchers("/comp/check").permitAll()
                .antMatchers("/user/save").permitAll()
                .antMatchers("/user/comp/**").permitAll()
                .antMatchers("/user/find/id").permitAll()
                .antMatchers("/refresh").permitAll()
                .antMatchers("/user/update/password").permitAll()
                .antMatchers("/open/**").permitAll()
                .antMatchers("/com/company").permitAll()
                .antMatchers("/ascust/**").permitAll()
                .antMatchers("/ctrl/**").permitAll()		// SMT정보기술 최근영 / vue 비동기 접근 테스트
                .anyRequest().authenticated().and()
                .exceptionHandling()
                .authenticationEntryPoint(jwtAuthenticationEntryPoint)
                .accessDeniedHandler(jwtAccessDeniedHandler).and()
                .apply(jwtSecurityConfig)
                .and()
                .build();
    }


    @Bean
    public CorsFilter corsFilter() {

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration config = new CorsConfiguration();

        config.setAllowCredentials(true);
        // 활성 프로파일 확인
        String[] activeProfiles = environment.getActiveProfiles();
        boolean isLocalProfile = Arrays.asList(activeProfiles).contains("local");
        if(isLocalProfile){
            //로봇에서 전송되는 데이터 때문에 우선 전체 허용으로 변경
            config.addAllowedOriginPattern("*");
        }else{
            config.addAllowedOriginPattern("*");

        }
        config.addAllowedHeader("*");
        config.addAllowedMethod("*");
        source.registerCorsConfiguration("/**", config);

        return new CorsFilter(source);
    }


    @Bean
    public PasswordEncoder passwordEncoder() {
        return new JwtAuthenticationEntryPoint.CustomPasswordEncoder();
    }
}