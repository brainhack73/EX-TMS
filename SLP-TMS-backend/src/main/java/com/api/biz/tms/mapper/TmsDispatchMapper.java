package com.api.biz.tms.mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface TmsDispatchMapper {
    List<Map<String, Object>> selectDispatches(Map<String, Object> param);
    Map<String, Object> selectDispatch(Map<String, Object> param);
}


