
package com.api.framework.mapper;

import com.api.utils.mybatis.aliases.CHashMap;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;

@Mapper
public interface MenuMapper {
    List<CHashMap> getMenu(HashMap<String, Object> param);
}

