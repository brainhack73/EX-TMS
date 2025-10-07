package com.api.biz.tms.controller;

import com.api.biz.tms.mapper.TmsDispatchMapper;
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
public class TmsDispatchController {

    private final TmsDispatchMapper mapper;

    public TmsDispatchController(TmsDispatchMapper mapper) {
        this.mapper = mapper;
    }

    @GetMapping("/dispatches")
    public ResponseEntity<Object> dispatches(
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            @RequestParam(required = false) String client,
            @RequestParam(required = false) String driver,
            @RequestParam(required = false) String carId,
            @RequestParam(required = false) String status,
            @RequestParam(required = false, defaultValue = "0") Integer offset,
            @RequestParam(required = false, defaultValue = "100") Integer limit
    ) {
        Map<String, Object> param = new HashMap<>();
        param.put("startDate", startDate);
        param.put("endDate", endDate);
        param.put("client", client);
        param.put("driver", driver);
        param.put("carId", carId);
        param.put("status", status);
        param.put("offset", offset);
        param.put("limit", limit);

        List<Map<String, Object>> list = mapper.selectDispatches(param);

        Message message = new Message();
        message.setStatus(StatusEnum.OK);
        message.setMessage("SUCCESS");
        message.setData(list);
        return new ResponseEntity<>(message, HttpStatus.OK);
    }

    @GetMapping("/dispatches/{dsptchNo}")
    public ResponseEntity<Object> dispatch(
            @PathVariable String dsptchNo,
            @RequestParam(defaultValue = "HOUSE01") String houseCd,
            @RequestParam(defaultValue = "COM01") String comCd,
            @RequestParam(defaultValue = "TR01") String comId
    ) {
        Map<String, Object> param = new HashMap<>();
        param.put("houseCd", houseCd);
        param.put("comCd", comCd);
        param.put("comId", comId);
        param.put("dsptchNo", dsptchNo);

        Map<String, Object> result = mapper.selectDispatch(param);

        Message message = new Message();
        message.setStatus(StatusEnum.OK);
        message.setMessage("SUCCESS");
        message.setData(result);
        return new ResponseEntity<>(message, HttpStatus.OK);
    }
}


