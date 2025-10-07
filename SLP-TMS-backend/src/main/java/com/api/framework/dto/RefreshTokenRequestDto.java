package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotBlank;

@Getter
@Setter
public class RefreshTokenRequestDto {
    @NotBlank(message = "refreshToken은 필수입니다.")
    private String refreshToken;
} 