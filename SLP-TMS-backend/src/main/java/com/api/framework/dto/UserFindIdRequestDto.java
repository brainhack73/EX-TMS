package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotBlank;

@Getter
@Setter
public class UserFindIdRequestDto {
    @NotBlank(message = "usrNm은 필수입니다.")
    private String usrNm;

    @NotBlank(message = "usrHhpNo는 필수입니다.")
    private String usrHhpNo;
} 