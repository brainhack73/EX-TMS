package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.NotBlank;

@Getter
@Setter
public class RoleMenuListRequestDto {
    @NotNull(message = "roleId는 필수입니다.")
    private Long roleId;

    @NotBlank(message = "menuLevel은 필수입니다.")
    private String menuLevel;

    // sub/item일 때만 필요
    private Long parentUid;
} 