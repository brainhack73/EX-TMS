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
@Table(name = "fw_board_like_his")
public class FwBoardLikeHis {

    @Id
    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(name = "board_id", nullable = false, length = 50)
    private Long boardId;

    @Column(name = "board_dt_id", nullable = false, length = 50)
    private Long boardDtId;

    @Column(name = "house_cd", length = 10)
    private String houseCd;

    @Column(name = "com_cd", length = 10)
    private String comCd;

    @CreationTimestamp
    @Column(name = "frst_rgst_dttm", updatable = false)
    private Instant frstRgstDttm;

}