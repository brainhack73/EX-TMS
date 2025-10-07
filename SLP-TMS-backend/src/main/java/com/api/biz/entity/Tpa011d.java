package com.api.biz.entity;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import javax.persistence.*;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "tpa011d")
public class Tpa011d {
    @EmbeddedId
    private Tpa011dId id;

    @MapsId("houseCd")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "house_cd", nullable = false)
    private Tpa010m houseCd;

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

    @Column(name = "vl_frst_reg_yn", nullable = false, length = 1)
    private String vlFrstRegYn;

    @Column(name = "del_yn", nullable = false, length = 1)
    private String delYn;

    @Column(name = "frst_usr_id", nullable = false, length = 50)
    private String frstUsrId;

    @Column(name = "frst_rgst_dttm")
    private Instant frstRgstDttm;

    @Column(name = "lst_chg_usr_id", length = 50)
    private String lstChgUsrId;

    @Column(name = "lst_chg_dttm")
    private Instant lstChgDttm;

}