package com.api.biz.entity;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "tpa053h")
public class Tpa053h {
    @EmbeddedId
    private Tpa053hId id;

    @MapsId("id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Tpa050m tpa050m;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Tpa050m tpa050m1;

    @Column(name = "com_id", length = 10)
    private String comId;

    @Column(name = "ip_addr", nullable = false, length = 20)
    private String ipAddr;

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