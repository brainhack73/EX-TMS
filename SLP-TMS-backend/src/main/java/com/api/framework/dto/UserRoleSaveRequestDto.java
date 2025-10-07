package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.NotBlank;

@Getter
@Setter
public class UserRoleSaveRequestDto {
    @NotNull(message = "userUid는 필수입니다.")
    private Long userUid;

    @NotNull(message = "roleId는 필수입니다.")
    private Long roleId;

    @NotBlank(message = "houseCd는 필수입니다.")
    private String houseCd;
} 