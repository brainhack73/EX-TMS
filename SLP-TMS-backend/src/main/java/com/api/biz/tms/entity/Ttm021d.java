package com.api.biz.tms.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 배차정보 (ttm021d)
 */
@Entity
@Table(name = "ttm021d")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ttm021d {
    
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
    
    @Column(name = "car_id", length = 50, nullable = false)
    private String carId; // 차량번호
    
    @Column(name = "drivername", length = 50, nullable = false)
    private String driverName; // 기사이름
    
    @Column(name = "driverphone", length = 50, nullable = false)
    private String driverPhone; // 기사전화번호
    
    @Column(name = "invoiceno", length = 50)
    private String invoiceNo; // 송장번호
    
    @Column(name = "clnt_nm", length = 50)
    private String clntNm; // 거래처 명
    
    @Column(name = "car_orgn_addr", length = 255)
    private String carOrgnAddr; // 상차지
    
    @Column(name = "destination", length = 255)
    private String destination; // 하차지
    
    @Column(name = "itmecode", length = 50)
    private String itmecode; // 품명 코드
    
    @Column(name = "itemname", length = 50)
    private String itemname; // 품명
    
    @Column(name = "quantity", length = 50)
    private String quantity; // 수량
    
    @Column(name = "unit", length = 50)
    private String unit; // 단위
    
    @Column(name = "dsptch_dttm", length = 8)
    private String dsptchDttm; // 배차시간
    
    @Column(name = "dsptch_sts_cd", length = 50)
    private String dsptchStsCd; // 배차상태코드
    
    @Column(name = "pickup_dttm")
    private LocalDateTime pickupDttm; // 픽업시간
    
    @Column(name = "delivery_dttm")
    private LocalDateTime deliveryDttm; // 운송완료시간
    
    @Column(name = "transport_fee", length = 50)
    private String transportFee; // 운송료
    
    @Column(name = "dsptch_rmk1", length = 1000)
    private String dsptchRmk1; // 배차비고1
    
    @Column(name = "dsptch_rmk2", length = 1000)
    private String dsptchRmk2; // 배차비고2
    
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
