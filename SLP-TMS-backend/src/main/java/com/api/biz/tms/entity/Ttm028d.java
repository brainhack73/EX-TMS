package com.api.biz.tms.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 비상상황관리 (ttm028d)
 */
@Entity
@Table(name = "ttm028d")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ttm028d {
    
    @Id
    @Column(name = "house_cd", length = 10, nullable = false)
    private String houseCd;
    
    @Id
    @Column(name = "com_cd", length = 10, nullable = false)
    private String comCd;
    
    @Id
    @Column(name = "ordr_no", length = 50, nullable = false)
    private String ordrNo; // 접수번호
    
    @Id
    @Column(name = "com_id", length = 10, nullable = false)
    private String comId; // 운송사 ID
    
    @Id
    @Column(name = "dsptch_no", length = 50, nullable = false)
    private String dsptchNo; // 배차번호
    
    @Id
    @Column(name = "clnt_id", length = 10, nullable = false)
    private String clntId; // 거래처 ID
    
    @Id
    @Column(name = "emgncy_no", length = 50, nullable = false)
    private String emgncyNo; // 비상상황 No
    
    @Column(name = "emgncy_datetime", nullable = false)
    private LocalDateTime emgncyDatetime; // 발생시간
    
    @Column(name = "emgncy_tp_cd", length = 50, nullable = false)
    private String emgncyTpCd; // 비상상황 코드
    
    @Column(name = "emgncy_desc", length = 50, nullable = false)
    private String emgncyDesc; // 비상상황 내용
    
    @Column(name = "emgncy_loc", length = 255)
    private String emgncyLoc; // 비상상황 위치
    
    @Column(name = "emgncy_photo_url", length = 255)
    private String emgncyPhotoUrl; // 비상상황 사진url
    
    @Column(name = "emergency_sts_c", length = 50, nullable = false)
    private String emergencyStsC; // 비상상황 상태 코드
    
    @Column(name = "del_yn", length = 1, nullable = false)
    private String delYn; // 삭제여부
    
    @Column(name = "frst_usr_id", length = 50, nullable = false)
    private String frstUsrId; // 최초입력자ID
    
    @Column(name = "frst_rgst_dttm", nullable = false)
    private LocalDateTime frstRgstDttm; // 최초등록일시
    
    @Column(name = "lst_chg_usr_id", length = 50)
    private String lstChgUsrId; // 최종변경자ID
    
    @Column(name = "lst_chg_dttm")
    private LocalDateTime lstChgDttm; // 최종변경일시
}
