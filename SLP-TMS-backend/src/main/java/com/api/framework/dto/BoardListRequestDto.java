package com.api.framework.dto;

import javax.validation.constraints.NotNull;

public class BoardListRequestDto {
    private String userId;
    @NotNull(message = "boardId는 필수입니다.")
    private Long boardId;

    public BoardListRequestDto() {}

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Long getBoardId() {
        return boardId;
    }

    public void setBoardId(Long boardId) {
        this.boardId = boardId;
    }
} 