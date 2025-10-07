package com.api.biz.tms.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 주문정보 (ttm020m)
 */
@Entity
@Table(name = "ttm020m")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ttm020m {
    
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
    @Column(name = "clnt_id", length = 10, nullable = false)
    private String clntId; // 거래처 ID
    
    @Id
    @Column(name = "ordr_no", length = 50, nullable = false)
    private String ordrNo; // 접수번호
    
    @Column(name = "ordr_dttm", nullable = false)
    private LocalDateTime ordrDttm; // 접수시간
    
    @Column(name = "shpr_nm", length = 50)
    private String shprNm; // 화주명
    
    @Column(name = "ordr_stat_cd", length = 50)
    private String ordrStatCd; // 주문 상태코드
    
    @Column(name = "reqtr_nm", length = 50)
    private String reqtrNm; // 담당자명
    
    @Column(name = "ordr_orgn_addr", length = 255, nullable = false)
    private String ordrOrgnAddr; // 상차지
    
    @Column(name = "ordr_dest_addr", length = 255, nullable = false)
    private String ordrDestAddr; // 하차지
    
    @Column(name = "pu_req_dttm")
    private LocalDateTime puReqDttm; // 집하요청시간
    
    @Column(name = "delv_req_dttm")
    private LocalDateTime delvReqDttm; // 배송요청시간
    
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
