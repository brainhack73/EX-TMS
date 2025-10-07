package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotBlank;

@Getter
@Setter
public class ProgramSaveRequestDto {
    private String prgCd;

    @NotBlank(message = "houseCd는 필수입니다.")
    private String houseCd;

    @NotBlank(message = "prgNm은 필수입니다.")
    private String prgNm;

    @NotBlank(message = "prgUrl은 필수입니다.")
    private String prgUrl;

    @NotBlank(message = "isUse는 필수입니다.")
    private String isUse;

    private String prgDesc;
    private String remark;
} 