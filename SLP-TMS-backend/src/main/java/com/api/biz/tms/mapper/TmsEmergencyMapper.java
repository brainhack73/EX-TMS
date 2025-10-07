package com.api.biz.tms.mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface TmsEmergencyMapper {
    List<Map<String, Object>> selectEmergencies(Map<String, Object> param);
    Map<String, Object> selectEmergency(Map<String, Object> param);
    int insertEmergency(Map<String, Object> param);
    int updateEmergency(Map<String, Object> param);
    int deleteEmergency(Map<String, Object> param);
}

