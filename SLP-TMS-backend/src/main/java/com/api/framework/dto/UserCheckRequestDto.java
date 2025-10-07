package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotBlank;

@Getter
@Setter
public class UserCheckRequestDto {
    @NotBlank(message = "usrId는 필수입니다.")
    private String usrId;

    @NotBlank(message = "houseCd는 필수입니다.")
    private String houseCd;

    @NotBlank(message = "comId는 필수입니다.")
    private String comId;
} 