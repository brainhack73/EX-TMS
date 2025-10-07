package com.api.biz.entity;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "tpa010m")
public class Tpa010m {
    @Id
    @Column(name = "house_cd", nullable = false, length = 10)
    private String houseCd;

    @Column(name = "house_dsc", nullable = false)
    private String houseDsc;

    @Column(name = "com_id_yn", nullable = false, length = 1)
    private String comIdYn;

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