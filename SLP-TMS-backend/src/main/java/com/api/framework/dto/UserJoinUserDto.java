package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotBlank;

@Getter
@Setter
public class UserJoinUserDto {
    @NotBlank(message = "usrEmail은 필수입니다.")
    private String usrEmail;

    @NotBlank(message = "usrPw는 필수입니다.")
    private String usrPw;

    @NotBlank(message = "usrNm은 필수입니다.")
    private String usrNm;

    @NotBlank(message = "usrHhpNo는 필수입니다.")
    private String usrHhpNo;

    @NotBlank(message = "usrTelNo는 필수입니다.")
    private String usrTelNo;

    @NotBlank(message = "usrStCd는 필수입니다.")
    private String usrStCd;
} 