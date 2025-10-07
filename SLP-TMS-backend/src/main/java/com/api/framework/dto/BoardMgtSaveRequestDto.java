package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotBlank;

@Getter
@Setter
public class BoardMgtSaveRequestDto {
    private Long id;

    @NotBlank(message = "houseCd는 필수입니다.")
    private String houseCd;

    @NotBlank(message = "comCd는 필수입니다.")
    private String comCd;

    @NotBlank(message = "boardName은 필수입니다.")
    private String boardName;

    @NotBlank(message = "boardType은 필수입니다.")
    private String boardType;

    private String description;
    private String useYn;
    private String noticeYn;
    private String commentYn;
    private String attachYn;
} 