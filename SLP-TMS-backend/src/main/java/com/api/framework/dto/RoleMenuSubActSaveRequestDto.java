package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotNull;

@Getter
@Setter
public class RoleMenuSubActSaveRequestDto {
    @NotNull(message = "uid는 필수입니다.")
    private Long uid;

    @NotNull(message = "isActive는 필수입니다.")
    private Integer isActive;
} 