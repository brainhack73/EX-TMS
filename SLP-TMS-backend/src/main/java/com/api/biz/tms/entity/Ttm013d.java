package com.api.biz.tms.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 차량 기사정보 (ttm013d)
 */
@Entity
@Table(name = "ttm013d")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ttm013d {
    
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
    
    @Id
    @Column(name = "driver_id", length = 10, nullable = false)
    private String driverId; // 기사 ID
    
    @Column(name = "drivername", length = 50, nullable = false)
    private String driverName; // 기사이름
    
    @Column(name = "driverphone", length = 50, nullable = false)
    private String driverPhone; // 기사전화번호
    
    @Column(name = "driver_reg_no", length = 50)
    private String driverRegNo; // 기사운전면허번호
    
    @Column(name = "driver_add", length = 50)
    private String driverAdd; // 기사주소
    
    @Column(name = "driver_hire_dt", length = 8)
    private String driverHireDt; // 기사등록일
    
    @Column(name = "driver_sts_cd", length = 50)
    private String driverStsCd; // 기사상태코드
    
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
