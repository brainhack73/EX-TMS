package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotBlank;

@Getter
@Setter
public class UserDupCheckRequestDto {
    @NotBlank(message = "checkType은 필수입니다.")
    private String checkType;

    @NotBlank(message = "checkNo는 필수입니다.")
    private String checkNo;
} 