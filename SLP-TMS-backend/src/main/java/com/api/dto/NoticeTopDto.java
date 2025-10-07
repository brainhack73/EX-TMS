package com.api.dto;


import lombok.Data;

@Data
public class NoticeTopDto{
    Long id;
    Long boardId;
    String title;
    String cont;
}
