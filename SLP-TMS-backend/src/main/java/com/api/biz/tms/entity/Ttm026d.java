package com.api.biz.tms.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 주문정보 화물 (ttm026d)
 */
@Entity
@Table(name = "ttm026d")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ttm026d {
    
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
    @Column(name = "item_id", length = 50, nullable = false)
    private String itemId; // 화물 품명 id
    
    @Column(name = "itmecode", length = 50)
    private String itmecode; // 화물 품명 코드
    
    @Column(name = "itemname", length = 50, nullable = false)
    private String itemname; // 화물 품명
    
    @Column(name = "quantity", length = 50)
    private String quantity; // 화물 수량
    
    @Column(name = "unit", length = 50)
    private String unit; // 화물 수량 단위
    
    @Column(name = "item_wt", length = 50)
    private String itemWt; // 화물 중량
    
    @Column(name = "item_wt_unit", length = 50)
    private String itemWtUnit; // 화물 중량 단위
    
    @Column(name = "item_vl", length = 50)
    private String itemVl; // 화물 볼륨
    
    @Column(name = "item_rmk", length = 255)
    private String itemRmk; // 화물 품명 비고
    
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
