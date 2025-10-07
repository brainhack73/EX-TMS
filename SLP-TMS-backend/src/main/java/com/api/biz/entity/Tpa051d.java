package com.api.biz.entity;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "tpa051d")
public class Tpa051d {
    @EmbeddedId
    private Tpa051dId id;

    @Column(name = "dflt_yn", length = 1)
    private String dfltYn;

    @Column(name = "biz_fld_nm", length = 50)
    private String bizFldNm;

    @Column(name = "del_yn", length = 1)
    private String delYn;

    @Column(name = "frst_usr_id", updatable = false, nullable = false, length = 50)
    private String frstUsrId;

    @Column(name = "frst_rgst_dttm", updatable = false, nullable = false)
    private Instant frstRgstDttm;

    @Column(name = "lst_chg_usr_id", length = 50)
    private String lstChgUsrId;

    @Column(name = "lst_chg_dttm")
    private Instant lstChgDttm;

}