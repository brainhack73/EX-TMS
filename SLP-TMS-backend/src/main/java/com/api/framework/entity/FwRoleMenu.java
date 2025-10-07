package com.api.framework.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*;

@Getter
@Setter
@Entity
@Table(name = "fw_role_menu")
@ToString
public class FwRoleMenu {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "uid", nullable = false)
    private Long uid;

    @Column(name = "com_cd", length = 10)
    private String comCd;

    @Column(name = "house_cd", length = 10)
    private String houseCd;

    @Column(name = "role_id", nullable = false)
    private Long roleId;

    @Column(name = "p_uid")
    private Long parentUid;

    @Column(name = "menu_level", length = 10)
    private String menuLevel;

    @Column(name = "menu_title", length = 100)
    private String menuTitle;

    @Column(name = "menu_id")  // 🔹 FK (prg_cd 참조)
    private String menuId;

    @Column(name = "menu_order")
    private Integer menuOrder;

    @Column(name = "level")
    private Integer level;

    @Column(name = "is_active")
    private Integer isActive;

    @Column(name = "icon")
    private String icon;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "menu_id", referencedColumnName = "prg_cd", insertable = false, updatable = false)
    private FwProgramInfo programInfo;
}
