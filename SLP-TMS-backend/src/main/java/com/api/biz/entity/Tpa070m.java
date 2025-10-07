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
@Table(name = "tpa070m")
public class Tpa070m {
    @EmbeddedId
    private Tpa070mId id;

    @Column(name = "usr_id", nullable = false, length = 50)
    private String usrId;

    @Column(name = "mn_id", nullable = false, length = 20)
    private String mnId;

    @Column(name = "pg_url", nullable = false)
    private String pgUrl;

    @Column(name = "ip_addr", length = 20)
    private String ipAddr;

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