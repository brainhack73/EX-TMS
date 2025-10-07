package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.NotBlank;

@Getter
@Setter
public class RoleMenuSubDeleteRequestDto {
    @NotNull(message = "uid는 필수입니다.")
    private Long uid;

    @NotNull(message = "roleId는 필수입니다.")
    private Long roleId;

    @NotBlank(message = "menuLevel은 필수입니다.")
    private String menuLevel;
} 