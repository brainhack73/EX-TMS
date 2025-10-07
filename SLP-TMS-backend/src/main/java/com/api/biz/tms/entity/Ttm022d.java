package com.api.biz.tms.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 운송상태 (ttm022d)
 */
@Entity
@Table(name = "ttm022d")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ttm022d {
    
    @Id
    @Column(name = "house_cd", length = 10, nullable = false)
    private String houseCd;
    
    @Id
    @Column(name = "com_cd", length = 10, nullable = false)
    private String comCd;
    
    @Id
    @Column(name = "com_id", length = 10, nullable = false)
    private String comId;
    
    @Id
    @Column(name = "ordr_no", length = 50, nullable = false)
    private String ordrNo; // 접수번호
    
    @Id
    @Column(name = "clnt_id", length = 10, nullable = false)
    private String clntId; // 거래처 ID
    
    @Id
    @Column(name = "dsptch_no", length = 50, nullable = false)
    private String dsptchNo; // 배차번호
    
    @Id
    @Column(name = "qr_no", length = 50, nullable = false)
    private String qrNo; // QR일련번호
    
    @Column(name = "기사승인여부")
    private LocalDateTime driverApproval; // 기사승인여부
    
    @Column(name = "수령인이름", length = 50)
    private String recipientName; // 수령인이름
    
    @Column(name = "서명이미지 url", length = 50)
    private String signatureImageUrl; // 서명이미지 url
    
    @Column(name = "서명이미지")
    private byte[] signatureImage; // 서명이미지
    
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
