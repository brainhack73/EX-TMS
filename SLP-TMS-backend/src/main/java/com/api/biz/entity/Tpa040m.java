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
@Table(name = "tpa040m")
public class Tpa040m {
    @EmbeddedId
    private Tpa040mId id;

    @Column(name = "com_nm", nullable = false, length = 100)
    private String comNm;

    @Column(name = "com_reg_no", nullable = false, length = 50)
    private String comRegNo;

    @Column(name = "rep_tel_no", nullable = false, length = 30)
    private String repTelNo;

    @Column(name = "rep_email", nullable = false, length = 40)
    private String repEmail;

    @Column(name = "zip_cd", nullable = false, length = 5)
    private String zipCd;

    @Column(name = "bs_addr", nullable = false)
    private String bsAddr;

    @Column(name = "dt_addr", nullable = false)
    private String dtAddr;

    @Column(name = "aprvd_dttm")
    private Instant aprvdDttm;

    @Column(name = "pay_bgn_dt", length = 8)
    private String payBgnDt;

    @Column(name = "rmrks")
    private String rmrks;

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