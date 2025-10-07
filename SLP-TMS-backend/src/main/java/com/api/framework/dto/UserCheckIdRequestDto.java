package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotBlank;

@Getter
@Setter
public class UserCheckIdRequestDto {
    @NotBlank(message = "usrId는 필수입니다.")
    private String usrId;

    @NotBlank(message = "usrNm은 필수입니다.")
    private String usrNm;
} 