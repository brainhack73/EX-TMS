package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.NotBlank;

@Getter
@Setter
public class RoleMenuSubSaveRequestDto {
    @NotNull(message = "roleId는 필수입니다.")
    private Long roleId;

    @NotBlank(message = "menuLevel은 필수입니다.")
    private String menuLevel;

    // sub/item일 때만 필요
    private Long parentUid;

    @NotBlank(message = "menuTitle은 필수입니다.")
    private String menuTitle;

    @NotBlank(message = "menuId는 필수입니다.")
    private String menuId;

    private Integer menuOrder;
    private Integer level;

    @NotNull(message = "isActive는 필수입니다.")
    private Integer isActive;

    private String comCd;
    private String houseCd;
    private String icon;
} 