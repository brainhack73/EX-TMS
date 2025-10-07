package com.api.biz.tms.mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface TmsStatsMapper {
    List<Map<String, Object>> selectStatsSummary(Map<String, Object> param);
    List<Map<String, Object>> selectStatsByClient(Map<String, Object> param);
    List<Map<String, Object>> selectStatsByRoute(Map<String, Object> param);
    List<Map<String, Object>> selectStatsByDriver(Map<String, Object> param);
}


