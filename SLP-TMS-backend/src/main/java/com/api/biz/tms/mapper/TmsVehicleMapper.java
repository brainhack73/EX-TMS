package com.api.biz.tms.mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface TmsVehicleMapper {
    List<Map<String, Object>> selectVehicles(Map<String, Object> param);
    List<Map<String, Object>> selectMaintenanceHistory(Map<String, Object> param);
    List<Map<String, Object>> selectDriverInfo(Map<String, Object> param);
}



