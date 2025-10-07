package com.api.biz.dto;

import com.api.biz.entity.Tpa050m;
import com.api.biz.entity.Tpa050mId;
import lombok.Getter;
import lombok.Setter;
import lombok.Builder;
import java.time.Instant;

@Getter
@Setter
@Builder
public class Tpa050mDto {
    // 복합키 관련 필드
    private String houseCd;
    private String usrId;
    // 엔티티 필드
    private String comId;
    private String usrPw;
    private String usrNm;
    private String usrEmail;
    private String aprvdEmailYn;
    private String usrTelNo;
    private String usrHhpNo;
    private Instant lstLginDttm;
    private Instant wthdrwlDttm;
    private Instant rgtAprvlDttm;
    private String admYn;
    private String usrStCd;
    private String usrAgrmnt;
    private Instant usrAgrmntDttm;
    private String delYn;
    private String frstUsrId;
    private Instant frstRgstDttm;
    private String lstChgUsrId;
    private Instant lstChgDttm;

    // Entity -> DTO 변환 메서드
    public static Tpa050mDto fromEntity(Tpa050m entity) {
        return Tpa050mDto.builder()
                .houseCd(entity.getId().getHouseCd())
                .usrId(entity.getId().getUsrId())
                .comId(entity.getComId())
                .usrPw(entity.getUsrPw())
                .usrNm(entity.getUsrNm())
                .usrEmail(entity.getUsrEmail())
                .aprvdEmailYn(entity.getAprvdEmailYn())
                .usrTelNo(entity.getUsrTelNo())
                .usrHhpNo(entity.getUsrHhpNo())
                .lstLginDttm(entity.getLstLginDttm())
                .wthdrwlDttm(entity.getWthdrwlDttm())
                .rgtAprvlDttm(entity.getRgtAprvlDttm())
                .admYn(entity.getAdmYn())
                .usrStCd(entity.getUsrStCd())
                .usrAgrmnt(entity.getUsrAgrmnt())
                .usrAgrmntDttm(entity.getUsrAgrmntDttm())
                .delYn(entity.getDelYn())
                .frstUsrId(entity.getFrstUsrId())
                .frstRgstDttm(entity.getFrstRgstDttm())
                .lstChgUsrId(entity.getLstChgUsrId())
                .lstChgDttm(entity.getLstChgDttm())
                .build();
    }

    // DTO -> Entity 변환 메서드
    public Tpa050m toEntity() {
        Tpa050m entity = new Tpa050m();
        Tpa050mId id = new Tpa050mId();

        // 복합키 설정
        id.setHouseCd(this.houseCd);
        id.setUsrId(this.usrId);
        entity.setComId(this.comId);
        entity.setId(id);

        // 나머지 필드 설정
        entity.setUsrPw(this.usrPw);
        entity.setUsrNm(this.usrNm);
        entity.setUsrEmail(this.usrEmail);
        entity.setAprvdEmailYn(this.aprvdEmailYn);
        entity.setUsrTelNo(this.usrTelNo);
        entity.setUsrHhpNo(this.usrHhpNo);
        entity.setLstLginDttm(this.lstLginDttm);
        entity.setWthdrwlDttm(this.wthdrwlDttm);
        entity.setRgtAprvlDttm(this.rgtAprvlDttm);
        entity.setAdmYn(this.admYn);
        entity.setUsrStCd(this.usrStCd);
        entity.setUsrAgrmnt(this.usrAgrmnt);
        entity.setUsrAgrmntDttm(this.usrAgrmntDttm);
        entity.setDelYn(this.delYn);
        entity.setFrstUsrId(this.frstUsrId);
        entity.setFrstRgstDttm(this.frstRgstDttm);
        entity.setLstChgUsrId(this.lstChgUsrId);
        entity.setLstChgDttm(this.lstChgDttm);

        return entity;
    }
}