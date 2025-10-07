package com.api.biz.tms.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 차량 마스터 (ttm011d)
 */
@Entity
@Table(name = "ttm011d")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ttm011d {
    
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
    @Column(name = "car_id", length = 50, nullable = false)
    private String carId; // 차량 ID
    
    @Column(name = "car_reg_no", length = 50, nullable = false)
    private String carRegNo; // 차량번호
    
    @Column(name = "car_name", length = 50)
    private String carName; // 차량명
    
    @Column(name = "car_yr_spc", length = 50)
    private String carYrSpc; // 차량년식
    
    @Column(name = "car_tp_cd", length = 50)
    private String carTpCd; // 차량타입 CODE
    
    @Column(name = "car_tn", length = 50)
    private String carTn; // 차량톤수
    
    @Column(name = "car_tr_lngth", length = 50)
    private String carTrLngth; // 적재할길이
    
    @Column(name = "car_load_wt", length = 50)
    private String carLoadWt; // 적재중량
    
    @Column(name = "car_load_vl", length = 50)
    private String carLoadVl; // 적재볼륨
    
    @Column(name = "dngr_yn", length = 5)
    private String dngrYn; // 위험품운송여부
    
    @Column(name = "chem_yn", length = 5)
    private String chemYn; // 화학물운송여부
    
    @Column(name = "bt_yn", length = 5)
    private String btYn; // 보세운송여부
    
    @Column(name = "car_sts_cd", length = 5)
    private String carStsCd; // 차량상태 CODE
    
    @Column(name = "car_expr_date", length = 8)
    private String carExprDate; // 차량관리 해지일자
    
    @Column(name = "car_reg_date", length = 8)
    private String carRegDate; // 차량관리 등록일자
    
    @Column(name = "car_rmk1", length = 255)
    private String carRmk1; // 차량 비고1
    
    @Column(name = "car_rmk2", length = 255)
    private String carRmk2; // 차량 비고2
    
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
