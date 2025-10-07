package com.api.framework.entity;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import javax.persistence.*;
import java.time.Instant;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "fw_board_mgt")
public class FwBoardMgt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "uid", nullable = false)
    private Long id;

    @Column(name = "house_cd", length = 10)
    private String houseCd;

    @Column(name = "com_cd", length = 10)
    private String comCd;

    @Column(name = "board_name", nullable = false)
    private String boardName;

    @Column(name = "description")
    private String description;

    @Column(name = "board_type", nullable = false, length = 50)
    private String boardType;

    @Column(name = "use_yn")
    private String useYn;

    @Column(name = "notice_yn")
    private String noticeYn;

    @Column(name = "comment_yn")
    private String commentYn;

    @Column(name = "attach_yn")
    private String attachYn;

    @Column(name = "del_yn")
    private String delYn;

    @CreationTimestamp
    @Column(name = "frst_rgst_dttm", updatable = false)
    private Instant frstRgstDttm;

    @Column(name = "lst_chg_dttm")
    @LastModifiedDate
    private Instant lstChgDttm;

}