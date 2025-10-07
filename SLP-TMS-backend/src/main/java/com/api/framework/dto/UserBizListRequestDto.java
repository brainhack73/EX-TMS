package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotBlank;

@Getter
@Setter
public class UserBizListRequestDto {
    @NotBlank(message = "usrId는 필수입니다.")
    private String usrId;

    @NotBlank(message = "houseCd는 필수입니다.")
    private String houseCd;
    
    private String comCd;
} 