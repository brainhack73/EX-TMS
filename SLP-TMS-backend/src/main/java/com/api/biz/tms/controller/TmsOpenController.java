package com.api.biz.tms.controller;

import com.api.dto.Message;
import com.api.dto.StatusEnum;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/open/tms")
public class TmsOpenController {

    @GetMapping("/orders")
    public ResponseEntity<Object> orders() {
        Message message = new Message();
        // TODO: 실제 tms 스키마의 주문 테이블 조회로 대체 예정
        List<Object> emptyList = new ArrayList<>();
        message.setStatus(StatusEnum.OK);
        message.setMessage("SUCCESS");
        message.setData(emptyList);
        return new ResponseEntity<>(message, HttpStatus.OK);
    }
}



