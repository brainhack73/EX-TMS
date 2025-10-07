package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotBlank;

@Getter
@Setter
public class UserBizInfoDto {
    private String houseCd; // @NotBlank 제거 - 프론트엔드에서 자동으로 설정됨

    @NotBlank(message = "bizFldCd는 필수입니다.")
    private String bizFldCd;

    @NotBlank(message = "bizFldNm은 필수입니다.")
    private String bizFldNm;

    private boolean isChecked;
} 