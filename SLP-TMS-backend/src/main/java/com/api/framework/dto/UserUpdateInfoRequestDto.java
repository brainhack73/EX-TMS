package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import java.util.List;

@Getter
@Setter
public class UserUpdateInfoRequestDto {
    @NotBlank(message = "usrId는 필수입니다.")
    private String usrId;

    @NotBlank(message = "houseCd는 필수입니다.")
    private String houseCd;

    @NotBlank(message = "comId는 필수입니다.")
    private String comId;

    @NotBlank(message = "usrNm은 필수입니다.")
    private String usrNm;

    @NotBlank(message = "usrHhpNo는 필수입니다.")
    private String usrHhpNo;

    private String passwd;
    private String newPasswd;

    @Valid
    private List<UserBizInfoDto> bizList;
} 