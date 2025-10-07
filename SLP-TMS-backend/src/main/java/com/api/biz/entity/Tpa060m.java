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
@Table(name = "tpa060m")
public class Tpa060m {
    @EmbeddedId
    private Tpa060mId id;

    @Column(name = "mn_nm", nullable = false, length = 50)
    private String mnNm;

    @Column(name = "pg_url")
    private String pgUrl;

    @Column(name = "strd_path")
    private String strdPath;

    @Column(name = "dpth_vl", length = 2)
    private String dpthVl;

    @Column(name = "mn_seq_no", nullable = false, length = 2)
    private String mnSeqNo;

    @Column(name = "prnt_mn_id", length = 20)
    private String prntMnId;

    @Column(name = "dspl_yn", nullable = false, length = 1)
    private String dsplYn;

    @Column(name = "hlp_url")
    private String hlpUrl;

    @Column(name = "mbl_yn", nullable = false, length = 1)
    private String mblYn;

    @Column(name = "use_yn", nullable = false, length = 1)
    private String useYn;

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