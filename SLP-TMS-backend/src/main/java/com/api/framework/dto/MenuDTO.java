package com.api.framework.dto;

import com.api.framework.entity.FwRoleMenu;
import lombok.Data;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Data
public class MenuDTO {
    private Long uid;
    private Long roleId;
    private Long parentUid;
    private String menuLevel;
    private String menuTitle;
    private String menuId;
    private Integer menuOrder;
    private Integer isActive;
    private String icon;
    private String url;

    public MenuDTO(FwRoleMenu roleMenu) {
        this.uid = roleMenu.getUid();
        this.roleId = roleMenu.getRoleId();
        this.parentUid = roleMenu.getParentUid();
        this.menuLevel = roleMenu.getMenuLevel();
        this.menuTitle = roleMenu.getMenuTitle();
        this.menuId = roleMenu.getMenuId();
        this.menuOrder = roleMenu.getMenuOrder();
        this.isActive = roleMenu.getIsActive();
        this.icon = roleMenu.getIcon();
    }
}
