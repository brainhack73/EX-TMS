
package com.api.framework.mapper;

import com.api.utils.mybatis.aliases.CHashMap;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;

@Mapper
public interface BoardMapper {
    List<CHashMap> selectBoardList(com.api.framework.dto.BoardListRequestDto param);

    void viewCntUpate(HashMap<String, Object> param);
    void LikeDel(HashMap<String, Object> param);
    void LikeAdd(HashMap<String, Object> param);
    List<CHashMap> selectNotice3LimitList(HashMap<String, Object> param);
}

