package com.api.biz.tms.controller;

import com.api.biz.tms.mapper.TmsOrderMapper;
import com.api.dto.Message;
import com.api.dto.StatusEnum;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tms")
public class TmsOrderController {

    private final TmsOrderMapper mapper;

    public TmsOrderController(TmsOrderMapper mapper) {
        this.mapper = mapper;
    }

    @GetMapping("/orders")
    public ResponseEntity<Object> orders(
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            @RequestParam(required = false) String client,
            @RequestParam(required = false, name = "from") String fromAddr,
            @RequestParam(required = false, name = "to") String toAddr,
            @RequestParam(required = false) String status,
            @RequestParam(required = false, defaultValue = "0") Integer offset,
            @RequestParam(required = false, defaultValue = "100") Integer limit
    ) {
        Map<String, Object> param = new HashMap<>();
        param.put("startDate", startDate);
        param.put("endDate", endDate);
        param.put("client", client);
        param.put("fromAddr", fromAddr);
        param.put("toAddr", toAddr);
        param.put("status", status);
        param.put("offset", offset);
        param.put("limit", limit);

        List<Map<String, Object>> list = mapper.selectOrders(param);

        Message message = new Message();
        message.setStatus(StatusEnum.OK);
        message.setMessage("SUCCESS");
        message.setData(list);
        return new ResponseEntity<>(message, HttpStatus.OK);
    }
}



