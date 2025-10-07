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
@Table(name = "tpa012d")
public class Tpa012d {
    @EmbeddedId
    private Tpa012dId id;

    @MapsId("houseCd")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "house_cd", nullable = false)
    private Tpa010m houseCd;

    @Column(name = "if_nm", length = 100)
    private String ifNm;

    @Column(name = "if_cntr", length = 100)
    private String ifCntr;

    @Column(name = "if_url")
    private String ifUrl;

    @Column(name = "encd_key")
    private String encdKey;

    @Column(name = "decd_key")
    private String decdKey;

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