package com.api.biz.tms.controller;

import com.api.biz.tms.mapper.TmsStatsMapper;
import com.api.dto.Message;
import com.api.dto.StatusEnum;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tms")
public class TmsStatsController {

    private final TmsStatsMapper mapper;

    public TmsStatsController(TmsStatsMapper mapper) {
        this.mapper = mapper;
    }

    @GetMapping("/stats/summary")
    public ResponseEntity<Object> summary(
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate
    ) {
        Map<String, Object> param = new HashMap<>();
        param.put("startDate", startDate);
        param.put("endDate", endDate);

        List<Map<String, Object>> list = mapper.selectStatsSummary(param);

        Message message = new Message();
        message.setStatus(StatusEnum.OK);
        message.setMessage("SUCCESS");
        message.setData(list.isEmpty() ? Map.of() : list.get(0));
        return new ResponseEntity<>(message, HttpStatus.OK);
    }

    @GetMapping("/stats/by-client")
    public ResponseEntity<Object> byClient(
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate
    ) {
        Map<String, Object> param = new HashMap<>();
        param.put("startDate", startDate);
        param.put("endDate", endDate);

        List<Map<String, Object>> list = mapper.selectStatsByClient(param);

        Message message = new Message();
        message.setStatus(StatusEnum.OK);
        message.setMessage("SUCCESS");
        message.setData(list);
        return new ResponseEntity<>(message, HttpStatus.OK);
    }

    @GetMapping("/stats/by-route")
    public ResponseEntity<Object> byRoute(
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate
    ) {
        Map<String, Object> param = new HashMap<>();
        param.put("startDate", startDate);
        param.put("endDate", endDate);

        List<Map<String, Object>> list = mapper.selectStatsByRoute(param);

        Message message = new Message();
        message.setStatus(StatusEnum.OK);
        message.setMessage("SUCCESS");
        message.setData(list);
        return new ResponseEntity<>(message, HttpStatus.OK);
    }

    @GetMapping("/stats/by-driver")
    public ResponseEntity<Object> byDriver(
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate
    ) {
        Map<String, Object> param = new HashMap<>();
        param.put("startDate", startDate);
        param.put("endDate", endDate);

        List<Map<String, Object>> list = mapper.selectStatsByDriver(param);

        Message message = new Message();
        message.setStatus(StatusEnum.OK);
        message.setMessage("SUCCESS");
        message.setData(list);
        return new ResponseEntity<>(message, HttpStatus.OK);
    }
}


