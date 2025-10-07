package com.api.biz.tms.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 운송사별 거래처 (ttm015d)
 */
@Entity
@Table(name = "ttm015d")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ttm015d {
    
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
    
    @Column(name = "clnt_nm", length = 50)
    private String clntNm; // 거래처 명
    
    @Column(name = "clnt_tp_cd", length = 5)
    private String clntTpCd; // 거래처 유형코드
    
    @Column(name = "clnt_biz_reg_no", length = 50)
    private String clntBizRegNo; // 거래처 사업자번호
    
    @Column(name = "clnt_addr", length = 255)
    private String clntAddr; // 거래처 주소
    
    @Column(name = "clnt_mngr_nm", length = 50)
    private String clntMngrNm; // 거래처 담당자
    
    @Column(name = "clnt_mngr_pno", length = 50)
    private String clntMngrPno; // 거래처 담당자연락처
    
    @Column(name = "clnt_mngr_ema", length = 255)
    private String clntMngrEma; // 거래처 담당자이메일
    
    @Column(name = "clnt_bank_nm", length = 255)
    private String clntBankNm; // 거래처 계좌 은행
    
    @Column(name = "clnt_bank_no", length = 255)
    private String clntBankNo; // 거래처 계좌번호
    
    @Column(name = "clnt_sales_cd", length = 5)
    private String clntSalesCd; // 거래처 매입매출 구분
    
    @Column(name = "clnt_bill_rmk", length = 255)
    private String clntBillRmk; // 거래처 정산 정보
    
    @Column(name = "clnt_sts_cd", length = 5)
    private String clntStsCd; // 거래처 상태 코드
    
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
