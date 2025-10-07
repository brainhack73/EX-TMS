package com.api.biz.tms.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 운송관리 마스터 - 운송사 관리 (ttm010m)
 */
@Entity
@Table(name = "ttm010m")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ttm010m {
    
    @Id
    @Column(name = "house_cd", length = 10, nullable = false)
    private String houseCd;
    
    @Id
    @Column(name = "com_cd", length = 10, nullable = false)
    private String comCd;
    
    @Id
    @Column(name = "com_id", length = 10, nullable = false)
    private String comId;
    
    @Column(name = "tr_nm", length = 50)
    private String trNm; // 운송사명
    
    @Column(name = "tr_tp_cd", length = 50)
    private String trTpCd; // 운송사 코드
    
    @Column(name = "tr_biz_reg_no", length = 50)
    private String trBizRegNo; // 운송사 사업자번호
    
    @Column(name = "tr_addr", length = 255)
    private String trAddr; // 운송사 주소
    
    @Column(name = "tr_mngr_nm", length = 50)
    private String trMngrNm; // 운송사 담당자
    
    @Column(name = "tr_mngr_pno", length = 50)
    private String trMngrPno; // 운송사 담당자연락처
    
    @Column(name = "tr_mngr_email", length = 255)
    private String trMngrEmail; // 운송사 담당자이메일
    
    @Column(name = "tr_bank_nm", length = 255)
    private String trBankNm; // 운송사 계좌 은행
    
    @Column(name = "tr_bank_no", length = 255)
    private String trBankNo; // 운송사 계좌번호
    
    @Column(name = "tr_bill_rmk", length = 255)
    private String trBillRmk; // 정산 정보
    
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
