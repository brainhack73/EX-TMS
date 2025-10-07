package com.api.biz.tms.controller;

import com.api.biz.tms.mapper.TmsVehicleMapper;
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
public class TmsVehicleController {

    private final TmsVehicleMapper mapper;

    public TmsVehicleController(TmsVehicleMapper mapper) {
        this.mapper = mapper;
    }

    @GetMapping("/vehicles")
    public ResponseEntity<Object> vehicles(
            @RequestParam(required = false) String carId,
            @RequestParam(required = false) String carRegNo,
            @RequestParam(required = false) String carStsCd,
            @RequestParam(required = false, defaultValue = "0") Integer offset,
            @RequestParam(required = false, defaultValue = "100") Integer limit
    ) {
        Map<String, Object> param = new HashMap<>();
        param.put("carId", carId);
        param.put("carRegNo", carRegNo);
        param.put("carStsCd", carStsCd);
        param.put("offset", offset);
        param.put("limit", limit);

        List<Map<String, Object>> list = mapper.selectVehicles(param);

        Message message = new Message();
        message.setStatus(StatusEnum.OK);
        message.setMessage("SUCCESS");
        message.setData(list);
        return new ResponseEntity<>(message, HttpStatus.OK);
    }

    @GetMapping("/vehicles/{carId}/maintenance")
    public ResponseEntity<Object> maintenanceHistory(
            @PathVariable String carId,
            @RequestParam(required = false, defaultValue = "0") Integer offset,
            @RequestParam(required = false, defaultValue = "100") Integer limit
    ) {
        Map<String, Object> param = new HashMap<>();
        param.put("carId", carId);
        param.put("offset", offset);
        param.put("limit", limit);

        List<Map<String, Object>> list = mapper.selectMaintenanceHistory(param);

        Message message = new Message();
        message.setStatus(StatusEnum.OK);
        message.setMessage("SUCCESS");
        message.setData(list);
        return new ResponseEntity<>(message, HttpStatus.OK);
    }

    @GetMapping("/vehicles/{carId}/drivers")
    public ResponseEntity<Object> driverInfo(
            @PathVariable String carId,
            @RequestParam(required = false, defaultValue = "0") Integer offset,
            @RequestParam(required = false, defaultValue = "100") Integer limit
    ) {
        Map<String, Object> param = new HashMap<>();
        param.put("carId", carId);
        param.put("offset", offset);
        param.put("limit", limit);

        List<Map<String, Object>> list = mapper.selectDriverInfo(param);

        Message message = new Message();
        message.setStatus(StatusEnum.OK);
        message.setMessage("SUCCESS");
        message.setData(list);
        return new ResponseEntity<>(message, HttpStatus.OK);
    }
}



