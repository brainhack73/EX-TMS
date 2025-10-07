package com.api.framework.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*;
import java.time.Instant;

@Getter
@Setter
@Entity
@ToString
@Table(name = "fw_common_code_dtl")
public class FwCommonCodeDtl {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "uid", nullable = false)
    private Long id;

    @Column(name = "house_cd", length = 10)
    private String houseCd;

    @Column(name = "com_cd", length = 10)
    private String comCd;

    @Column(name = "code", nullable = false, length = 100)
    private String code;

    @Column(name = "code_nm", length = 100)
    private String codeNm;

    @Column(name = "ref1", length = 100)
    private String ref1;

    @Column(name = "ref2", length = 100)
    private String ref2;

    @Column(name = "ref3", length = 100)
    private String ref3;

    @Column(name = "ref4", length = 100)
    private String ref4;

    @Column(name = "ref5", length = 100)
    private String ref5;

    @Column(name = "order_seq")
    private Integer orderSeq;

    @Column(name = "code_grp", nullable = false, length = 100)
    private String codeGrp;

    @Column(name = "frst_rgst_dttm")
    private Instant frstRgstDttm;

    @Column(name = "lst_chg_dttm")
    private Instant lstChgDttm;

    @Column(name = "frst_usr_id", length = 100)
    private String frstUsrId;

    @Column(name = "lst_chg_usr_id", length = 100)
    private String lstChgUsrId;

    @Column(name = "use_yn", length = 10)
    private String useYn;

    @Column(name = "del_yn", length = 5)
    private String delYn;

}