package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.NotBlank;

@Getter
@Setter
public class BoardCommentAddRequestDto {
    @NotBlank(message = "userId는 필수입니다.")
    private String userId;

    @NotNull(message = "boardId는 필수입니다.")
    private Long boardId;

    @NotNull(message = "boardDtId는 필수입니다.")
    private Long boardDtId;

    @NotBlank(message = "comment는 필수입니다.")
    private String comment;
} 