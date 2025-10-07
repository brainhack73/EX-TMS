package com.api.biz.entity;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "tpa050m")
public class Tpa050m {
    @EmbeddedId
    private Tpa050mId id;

    @Column(name = "usr_pw", nullable = false, length = 100)
    private String usrPw;

    @Column(name = "usr_nm", nullable = false, length = 50)
    private String usrNm;

    @Column(name = "com_id", nullable = false, length = 10)
    private String comId;

    @Column(name = "usr_email", nullable = false, length = 40)
    private String usrEmail;

    @Column(name = "aprvd_email_yn", length = 1)
    private String aprvdEmailYn;

    @Column(name = "usr_tel_no", nullable = false, length = 30)
    private String usrTelNo;

    @Column(name = "usr_hhp_no", nullable = false, length = 30)
    private String usrHhpNo;

    @Column(name = "lst_lgin_dttm")
    private Instant lstLginDttm;

    @Column(name = "wthdrwl_dttm")
    private Instant wthdrwlDttm;

    @Column(name = "rgt_aprvl_dttm")
    private Instant rgtAprvlDttm;

    @Column(name = "adm_yn", nullable = false, length = 1)
    private String admYn;

    @Column(name = "usr_st_cd", length = 2)
    private String usrStCd;

    @Column(name = "usr_agrmnt", length = 1)
    private String usrAgrmnt;

    @Column(name = "usr_agrmnt_dttm")
    private Instant usrAgrmntDttm;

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