package com.api.biz.tms.controller;

import com.api.biz.tms.mapper.TmsEmergencyMapper;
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
public class TmsEmergencyController {

    private final TmsEmergencyMapper mapper;

    public TmsEmergencyController(TmsEmergencyMapper mapper) {
        this.mapper = mapper;
    }

    @GetMapping("/emergencies")
    public ResponseEntity<Object> emergencies(
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            @RequestParam(required = false) String client,
            @RequestParam(required = false) String dsptchNo,
            @RequestParam(required = false) String status,
            @RequestParam(required = false, defaultValue = "0") Integer offset,
            @RequestParam(required = false, defaultValue = "100") Integer limit
    ) {
        Map<String, Object> param = new HashMap<>();
        param.put("startDate", startDate);
        param.put("endDate", endDate);
        param.put("client", client);
        param.put("dsptchNo", dsptchNo);
        param.put("status", status);
        param.put("offset", offset);
        param.put("limit", limit);

        List<Map<String, Object>> list = mapper.selectEmergencies(param);

        Message message = new Message();
        message.setStatus(StatusEnum.OK);
        message.setMessage("SUCCESS");
        message.setData(list);
        return new ResponseEntity<>(message, HttpStatus.OK);
    }

    @GetMapping("/emergencies/{dsptchNo}/{emgcyNo}")
    public ResponseEntity<Object> emergency(
            @PathVariable String dsptchNo,
            @PathVariable String emgcyNo,
            @RequestParam(defaultValue = "HOUSE01") String houseCd,
            @RequestParam(defaultValue = "COM01") String comCd,
            @RequestParam(defaultValue = "TR01") String comId
    ) {
        Map<String, Object> param = new HashMap<>();
        param.put("houseCd", houseCd);
        param.put("comCd", comCd);
        param.put("comId", comId);
        param.put("dsptchNo", dsptchNo);
        param.put("emgcyNo", emgcyNo);

        Map<String, Object> result = mapper.selectEmergency(param);

        Message message = new Message();
        message.setStatus(StatusEnum.OK);
        message.setMessage("SUCCESS");
        message.setData(result);
        return new ResponseEntity<>(message, HttpStatus.OK);
    }

    @PostMapping("/emergencies")
    public ResponseEntity<Object> createEmergency(@RequestBody Map<String, Object> param) {
        param.put("houseCd", param.getOrDefault("houseCd", "HOUSE01"));
        param.put("comCd", param.getOrDefault("comCd", "COM01"));
        param.put("comId", param.getOrDefault("comId", "TR01"));
        param.put("frstUsrId", param.getOrDefault("frstUsrId", "admin"));

        int result = mapper.insertEmergency(param);

        Message message = new Message();
        message.setStatus(StatusEnum.OK);
        message.setMessage("SUCCESS");
        message.setData(Map.of("affectedRows", result));
        return new ResponseEntity<>(message, HttpStatus.OK);
    }

    @PutMapping("/emergencies/{dsptchNo}/{emgcyNo}")
    public ResponseEntity<Object> updateEmergency(
            @PathVariable String dsptchNo,
            @PathVariable String emgcyNo,
            @RequestBody Map<String, Object> param
    ) {
        param.put("houseCd", param.getOrDefault("houseCd", "HOUSE01"));
        param.put("comCd", param.getOrDefault("comCd", "COM01"));
        param.put("comId", param.getOrDefault("comId", "TR01"));
        param.put("dsptchNo", dsptchNo);
        param.put("emgcyNo", emgcyNo);
        param.put("lstChgUsrId", param.getOrDefault("lstChgUsrId", "admin"));

        int result = mapper.updateEmergency(param);

        Message message = new Message();
        message.setStatus(StatusEnum.OK);
        message.setMessage("SUCCESS");
        message.setData(Map.of("affectedRows", result));
        return new ResponseEntity<>(message, HttpStatus.OK);
    }

    @DeleteMapping("/emergencies/{dsptchNo}/{emgcyNo}")
    public ResponseEntity<Object> deleteEmergency(
            @PathVariable String dsptchNo,
            @PathVariable String emgcyNo,
            @RequestParam(defaultValue = "HOUSE01") String houseCd,
            @RequestParam(defaultValue = "COM01") String comCd,
            @RequestParam(defaultValue = "TR01") String comId
    ) {
        Map<String, Object> param = new HashMap<>();
        param.put("houseCd", houseCd);
        param.put("comCd", comCd);
        param.put("comId", comId);
        param.put("dsptchNo", dsptchNo);
        param.put("emgcyNo", emgcyNo);
        param.put("lstChgUsrId", "admin");

        int result = mapper.deleteEmergency(param);

        Message message = new Message();
        message.setStatus(StatusEnum.OK);
        message.setMessage("SUCCESS");
        message.setData(Map.of("affectedRows", result));
        return new ResponseEntity<>(message, HttpStatus.OK);
    }
}


