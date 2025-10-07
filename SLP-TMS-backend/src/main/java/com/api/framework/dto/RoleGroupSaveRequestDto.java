package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotBlank;

@Getter
@Setter
public class RoleGroupSaveRequestDto {
    private Long id;

    @NotBlank(message = "houseCd는 필수입니다.")
    private String houseCd;

    @NotBlank(message = "roleName은 필수입니다.")
    private String roleName;

    private String description;
} 