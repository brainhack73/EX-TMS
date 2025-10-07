package com.api.biz.tms.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 차량 유지보수 정보 (ttm012d)
 */
@Entity
@Table(name = "ttm012d")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ttm012d {
    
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
    @Column(name = "car_mng_no", length = 50, nullable = false)
    private String carMngNo; // 차량 유지보수 번호
    
    @Column(name = "car_mng_cd", length = 50)
    private String carMngCd; // 차량 유지보수 CODE
    
    @Column(name = "car_mng_cnt", length = 255)
    private String carMngCnt; // 차량 유지보수 내용
    
    @Column(name = "car_mng_dt", length = 8)
    private String carMngDt; // 차량 유지보수 일자
    
    @Column(name = "car_mng_rmk1", length = 255)
    private String carMngRmk1; // 차량 유지보수 비고1
    
    @Column(name = "car_mng_rmk", length = 255)
    private String carMngRmk; // 차량 유지보수 비고2
    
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
