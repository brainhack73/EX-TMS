package com.api.framework.entity;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "fw_menu_role")
public class FwMenuRole {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "uid", nullable = false)
    private Long uid;

    @Column(name = "menu_code", nullable = false, length = 10)
    private String menuCode;

    @Column(name = "role_id", nullable = false)
    private int roleId;

    @Column(name = "frst_rgst_dttm")
    private Instant frstRgstDttm;

    @Column(name = "frst_usr_id", length = 30)
    private String frstUsrId;

    @Column(name = "lst_chg_dttm")
    private Instant lstChgDttm;

    @Column(name = "lst_chg_usr_id", length = 30)
    private String lstChgUsrId;

    @Column(name = "is_active", nullable = false, length = 1)
    private String isActive;

    @Column(name = "house_cd", nullable = false, length = 10)
    private String houseCd;

}