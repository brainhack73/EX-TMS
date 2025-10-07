package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotBlank;

@Getter
@Setter
public class CommCodeDtlListRequestDto {
    @NotBlank(message = "codeGrp는 필수입니다.")
    private String codeGrp;

    @NotBlank(message = "houseCd는 필수입니다.")
    private String houseCd;

    @NotBlank(message = "comCd는 필수입니다.")
    private String comCd;
} 