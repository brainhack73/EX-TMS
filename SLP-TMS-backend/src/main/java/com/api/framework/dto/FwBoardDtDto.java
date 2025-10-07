package com.api.framework.dto;

import com.api.framework.entity.FwBoardDt;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.NotBlank;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class FwBoardDtDto {

    private Long id;

    private String houseCd;
    private String comCd;
    @NotNull(message = "boardId는 필수입니다.")
    private Long boardId;
    @NotBlank(message = "boardType은 필수입니다.")
    private String boardType;
    @NotBlank(message = "title은 필수입니다.")
    private String title;
    private String cont;

    private String attachFileKey;
    private String fileTitle;

    private int viewCnt;
    private int likeCnt;

    private String noticeYn;
    private String delYn;

    private Instant frstRgstDttm;
    private String frstUsrId;

    private Instant lstChgDttm;
    private String lstChgUsrId;

    // 첨부 파일 (등록/수정 시 사용)
    private MultipartFile[] file;

    /**
     * DTO → Entity 변환 메서드
     */
    public FwBoardDt toEntity() {
        FwBoardDt entity = new FwBoardDt();
        entity.setId(this.id);
        entity.setHouseCd(this.houseCd);
        entity.setComCd(this.comCd);
        entity.setBoardId(this.boardId);
        entity.setBoardType(this.boardType);
        entity.setTitle(this.title);
        entity.setCont(this.cont);
        entity.setAttachFileKey(this.attachFileKey);
        entity.setViewCnt(this.viewCnt);
        entity.setLikeCnt(this.likeCnt);
        entity.setNoticeYn(this.noticeYn);
        entity.setDelYn(this.delYn);
        entity.setFrstUsrId(this.frstUsrId);
        entity.setLstChgUsrId(this.lstChgUsrId);
        // frstRgstDttm / upDt는 DB에서 자동 세팅되므로 보통 생략합니다.

        return entity;
    }
}
