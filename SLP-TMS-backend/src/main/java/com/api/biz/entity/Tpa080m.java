package com.api.biz.entity;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "tpa080m")
public class Tpa080m {
    @EmbeddedId
    private Tpa080mId id;

    @Column(name = "pg_url", nullable = false)
    private String pgUrl;

    @Column(name = "pg_nm", nullable = false, length = 50)
    private String pgNm;

    @Column(name = "pg_dsc", nullable = false, length = 100)
    private String pgDsc;

    @Column(name = "pg_use_yn", nullable = false, length = 1)
    private String pgUseYn;

    @Column(name = "login_yn", nullable = false, length = 1)
    private String loginYn;

    @Column(name = "mnl_url")
    private String mnlUrl;

    @Column(name = "del_yn", nullable = false, length = 1)
    private String delYn;

    @Column(name = "frst_usr_id", nullable = false, length = 50)
    private String frstUsrId;

    @Column(name = "frst_rgst_dttm", nullable = false)
    private Instant frstRgstDttm;

    @Column(name = "lst_chg_usr_id", length = 50)
    private String lstChgUsrId;

    @Column(name = "lst_chg_dttm")
    private Instant lstChgDttm;

}