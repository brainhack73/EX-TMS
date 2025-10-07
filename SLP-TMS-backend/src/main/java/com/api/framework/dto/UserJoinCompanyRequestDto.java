package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;

@Getter
@Setter
public class UserJoinCompanyRequestDto {
    @Valid
    @NotNull(message = "user 정보는 필수입니다.")
    private UserJoinUserDto user;

    @Valid
    @NotNull(message = "company 정보는 필수입니다.")
    private UserJoinCompanyDto company;

    @Valid
    @NotNull(message = "bizList는 필수입니다.")
    private List<UserBizInfoDto> bizList;
} 