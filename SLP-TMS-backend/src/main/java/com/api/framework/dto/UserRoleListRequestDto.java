package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.NotBlank;

@Getter
@Setter
public class UserRoleListRequestDto {
    @NotNull(message = "userUid는 필수입니다.")
    private Long userUid;

    @NotBlank(message = "houseCd는 필수입니다.")
    private String houseCd;
} 