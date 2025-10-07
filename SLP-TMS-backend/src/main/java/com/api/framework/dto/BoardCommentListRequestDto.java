package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotNull;

@Getter
@Setter
public class BoardCommentListRequestDto {
    @NotNull(message = "boardId는 필수입니다.")
    private Long boardId;

    @NotNull(message = "boardDtId는 필수입니다.")
    private Long boardDtId;
} 