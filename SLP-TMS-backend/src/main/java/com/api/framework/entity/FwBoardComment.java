package com.api.framework.entity;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import javax.persistence.*;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "fw_board_comment")
public class FwBoardComment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "uid", nullable = false)
    private Long id;

    @Column(name = "house_cd", length = 10)
    private String houseCd;

    @Column(name = "com_cd", length = 10)
    private String comCd;

    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(name = "board_id", nullable = false, length = 50)
    private Long boardId;

    @Column(name = "board_dt_id", nullable = false, length = 50)
    private Long boardDtId;

    @Column(name = "comment", nullable = false, length = 2000)
    private String comment;

    @CreationTimestamp
    @Column(name = "frst_rgst_dttm", updatable = false)
    private Instant frstRgstDttm;

}