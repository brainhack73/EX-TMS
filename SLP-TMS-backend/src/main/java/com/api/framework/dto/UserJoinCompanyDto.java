package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotBlank;

@Getter
@Setter
public class UserJoinCompanyDto {
    @NotBlank(message = "comNm은 필수입니다.")
    private String comNm;

    @NotBlank(message = "comRegNo는 필수입니다.")
    private String comRegNo;

    @NotBlank(message = "repTelNo는 필수입니다.")
    private String repTelNo;

    @NotBlank(message = "repEmail은 필수입니다.")
    private String repEmail;

    @NotBlank(message = "zipCd는 필수입니다.")
    private String zipCd;

    @NotBlank(message = "bsAddr은 필수입니다.")
    private String bsAddr;

    @NotBlank(message = "dtAddr은 필수입니다.")
    private String dtAddr;

    private String delYn;
}