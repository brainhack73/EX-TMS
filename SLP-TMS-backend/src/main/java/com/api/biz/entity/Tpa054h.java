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
@Table(name = "tpa054h")
public class Tpa054h {
    @EmbeddedId
    private Tpa054hId id;

    @Column(name = "com_id", length = 10)
    private String comId;

    @Column(name = "pw_bfr_chg", nullable = false, length = 50)
    private String pwBfrChg;

    @Column(name = "pw_aft_chg", nullable = false, length = 50)
    private String pwAftChg;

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