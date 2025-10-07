package com.api.framework.entity;


import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "fw_user")
public class FwUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "uid", nullable = false)
    private Long id;

    @Column(name = "house_cd", length = 10)
    private String houseCd;

    @Column(name = "user_id", nullable = false, length = 100)
    private String userId;

    @Column(name = "nick_nm", length = 100)
    private String nickNm;

    @Column(name = "pwd", length = 100)
    private String pwd;

    @Column(name = "site_id", length = 100)
    private String siteId;

    @Column(name = "status", length = 10)
    private String status;

    @Column(name = "frst_usr_id", length = 100)
    private String frstUsrId;

    @Column(name = "frst_rgst_dttm")
    private Instant frstRgstDttm;

    @Column(name = "lst_chg_dttm")
    private Instant lstChgDttm;

    @Column(name = "lst_chg_usr_id", length = 100)
    private String lstChgUsrId;

    @Column(name = "token", length = 300)
    private String token;

    @Column(name = "re_token", length = 300)
    private String reToken;

    @Column(name = "is_welder", length = 1)
    private String isWelder;

    @Column(name = "login_cnt")
    private int loginCnt;

}