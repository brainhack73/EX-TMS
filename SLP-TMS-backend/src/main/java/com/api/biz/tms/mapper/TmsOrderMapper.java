package com.api.biz.tms.mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface TmsOrderMapper {
    List<Map<String, Object>> selectOrders(Map<String, Object> param);
}



