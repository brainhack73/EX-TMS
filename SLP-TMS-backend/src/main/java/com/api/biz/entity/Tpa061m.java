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
@Table(name = "tpa061m")
public class Tpa061m {
    @EmbeddedId
    private Tpa061mId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Tpa060m tpa060m;

    @Column(name = "mn_nm", nullable = false, length = 50)
    private String mnNm;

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