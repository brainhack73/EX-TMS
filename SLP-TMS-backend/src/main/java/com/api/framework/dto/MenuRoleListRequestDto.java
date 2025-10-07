package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Getter
@Setter
public class MenuRoleListRequestDto {
    @NotBlank(message = "houseCd는 필수입니다.")
    private String houseCd;

    @NotNull(message = "roleId는 필수입니다.")
    private Integer roleId;
} 