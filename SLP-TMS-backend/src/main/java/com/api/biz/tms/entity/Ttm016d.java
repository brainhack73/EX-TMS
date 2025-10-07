package com.api.biz.tms.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 거래처별 품목 마스터 (ttm016d)
 */
@Entity
@Table(name = "ttm016d")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ttm016d {
    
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
    @Column(name = "clnt_item_id", length = 50, nullable = false)
    private String clntItemId; // 거래처 품명 ID
    
    @Column(name = "clnt_item_nm", length = 50, nullable = false)
    private String clntItemNm; // 거래처 품명
    
    @Column(name = "clnt_item_rmk", length = 255)
    private String clntItemRmk; // 거래처 품명 비고
    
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
