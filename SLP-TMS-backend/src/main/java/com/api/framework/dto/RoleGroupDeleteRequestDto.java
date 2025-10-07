package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.NotBlank;

@Getter
@Setter
public class RoleGroupDeleteRequestDto {
    @NotNull(message = "id는 필수입니다.")
    private Long id;

    @NotBlank(message = "houseCd는 필수입니다.")
    private String houseCd;
} 