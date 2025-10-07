package com.api.framework.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "fw_program_info")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "programInfo"})
@JsonInclude(JsonInclude.Include.NON_NULL)
@ToString
public class FwProgramInfo {
    @Id
    @Column(name = "prg_cd", nullable = false, length = 20)
    private String prgCd;

    @Column(name = "house_cd", length = 10)
    private String houseCd;

    @Column(name = "prg_nm", nullable = false)
    private String prgNm;

    @Column(name = "prg_url", nullable = false)
    private String prgUrl;

    @Column(name = "prg_desc")
    private String prgDesc;

    @Column(name = "is_use", nullable = false)
    private String isUse;

    @Column(name = "frst_rgst_dttm")
    private Instant frstRgstDttm;

    @Column(name = "frst_usr_id", length = 100)
    private String frstUsrId;

    @Column(name = "lst_chg_dttm")
    private Instant lstChgDttm;

    @Column(name = "lst_chg_usr_id", length = 100)
    private String lstChgUsrId;

    @Column(name = "remark")
    private String remark;

}