package com.api.framework.entity;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "fw_sys_policy")
public class FwSysPolicy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "uid", nullable = false)
    private Long id;

    @Column(name = "passwd_min_limit", nullable = false)
    private Integer passwdMinLimit;

    @Column(name = "login_max_limit", nullable = false)
    private Integer loginMaxLimit;

    @Column(name = "passwd_uppercase", nullable = false, length = 1)
    private String passwdUppercase;

    @Column(name = "passwd_numcase", nullable = false, length = 1)
    private String passwdNumcase;

    @Column(name = "passwd_specialchar", nullable = false, length = 1)
    private String passwdSpecialchar;

    @Column(name = "uppercase_min_limit", nullable = false)
    private Integer uppercaseMinLimit;

    @Column(name = "numcase_min_limit", nullable = false)
    private Integer numcaseMinLimit;

    @Column(name = "specialchar_min_limit", nullable = false)
    private Integer specialcharMinLimit;

    // Insert 시에만 반영
    @CreationTimestamp
    @Column(name = "frst_rgst_dttm", updatable = false)
    private Instant frstRgstDttm;

    @Column(name = "frst_usr_id", length = 100, updatable = false)
    private String frstUsrId;

    // Update 시에만 반영
    @UpdateTimestamp
    @Column(name = "lst_chg_dttm", insertable = false)
    private Instant lstChgDttm;

    @Column(name = "lst_chg_usr_id", length = 100, insertable = false)
    private String lstChgUsrId;
}
