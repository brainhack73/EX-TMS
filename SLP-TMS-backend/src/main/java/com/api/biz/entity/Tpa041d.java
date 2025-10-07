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
@Table(name = "tpa041d")
public class Tpa041d {
    @EmbeddedId
    private Tpa041dId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Tpa040m tpa040m;

    @Column(name = "biz_fld_nm", nullable = false, length = 50)
    private String bizFldNm;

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