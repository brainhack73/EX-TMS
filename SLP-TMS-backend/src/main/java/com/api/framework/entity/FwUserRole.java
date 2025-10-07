package com.api.framework.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*;

@Getter
@Setter
@Entity
@Table(name = "fw_user_role")
@ToString
public class FwUserRole {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "uid", nullable = false)
    private Long uid;

    @Column(name = "house_cd", length = 10)
    private String houseCd;

    @Column(name = "user_uid", nullable = false)
    private Long userUid;

    @Column(name = "role_id", nullable = false)
    private Long roleId;
}