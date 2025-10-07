package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotBlank;
import java.time.Instant;

@Getter
@Setter
public class CommCodeDtlSaveRequestDto {
    private Long id;

    @NotBlank(message = "houseCd는 필수입니다.")
    private String houseCd;

    @NotBlank(message = "comCd는 필수입니다.")
    private String comCd;

    @NotBlank(message = "code는 필수입니다.")
    private String code;

    private String codeNm;
    private String ref1;
    private String ref2;
    private String ref3;
    private String ref4;
    private String ref5;
    private Integer orderSeq;

    @NotBlank(message = "codeGrp는 필수입니다.")
    private String codeGrp;

    private String useYn;
    private String delYn;
} 