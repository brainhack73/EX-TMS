package com.api.framework.entity;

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
@Table(name = "fw_board_dt")
public class FwBoardDt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "uid", nullable = false)
    private Long id;

    @Column(name = "house_cd", length = 10)
    private String houseCd;

    @Column(name = "com_cd", length = 10)
    private String comCd;

    @Column(name = "board_id", nullable = false, length = 50)
    private Long boardId;

    @Column(name = "board_type", nullable = false, length = 50)
    private String boardType;

    @Column(name = "title" , nullable = false, length = 255 )
    private String title;

    @Column(name = "cont")
    private String cont;

    @Column(name = "attach_file_key")
    private String attachFileKey;

    @Column(name = "view_cnt")
    private int viewCnt;

    @Column(name = "like_cnt")
    private int likeCnt;

    @Column(name = "notice_yn")
    private String noticeYn;

    @Column(name = "del_yn")
    private String delYn;

    @CreationTimestamp
    @Column(name = "frst_rgst_dttm")
    private Instant frstRgstDttm;

    @Column(name = "frst_usr_id")
    private String frstUsrId;

    @Column(name = "lst_chg_dttm" )
    @LastModifiedDate
    private Instant lstChgDttm;

    @Column(name = "lst_chg_usr_id")
    private String lstChgUsrId;
}