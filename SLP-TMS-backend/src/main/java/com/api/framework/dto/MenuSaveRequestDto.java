package com.api.framework.dto;

import com.api.framework.entity.FwMenu;
import lombok.Getter;
import lombok.Setter;
import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import java.util.List;

@Getter
@Setter
public class MenuSaveRequestDto {
    @NotEmpty(message = "menus는 비어 있을 수 없습니다.")
    @Valid
    private List<FwMenu> menus;
} 