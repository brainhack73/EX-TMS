package com.api.framework.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.data.annotation.LastModifiedDate;

import javax.persistence.*;
import java.time.Instant;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "fw_menu")
public class FwMenu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "uid", nullable = false)
    private Long uid;

    @Column(name = "code")
    private String code;

    @Column(name = "p_code")
    private String pCode;

    @Column(name = "sort_no")
    private Integer sortNo;

    @Column(name = "level")
    private Integer level;

    @Column(name = "title", length = 100)
    private String title;

    @Column(name = "en_title", length = 100)
    private String enTitle;

    @Column(name = "is_active")
    private Integer isActive;

    @Column(name = "icon", length = 100)
    private String icon;

    @Column(name = "house_cd", length = 10)
    private String houseCd;

    @Column(name = "prg_cd", length = 10)
    private String prgCd;

    @CreationTimestamp
    @Column(name = "frst_rgst_dttm", updatable = false)
    private Instant frstRgstDttm;

    @Column(name = "frst_usr_id")
    private String frstUsrId;

    @Column(name = "lst_chg_dttm" , updatable = false)
    private Instant lstChgDttm;

    @Column(name = "lst_chg_usr_id")
    private String lstChgUsrId;

    @OneToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "prg_cd", referencedColumnName = "prg_cd", insertable = false, updatable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private FwProgramInfo programInfo;

    // prgCd가 null이거나 빈 문자열이면 programInfo를 null로 반환하는 getter 추가
    public FwProgramInfo getProgramInfo() {
        if (prgCd == null || prgCd.trim().isEmpty()) {
            return null;
        }
        return programInfo;
    }



}