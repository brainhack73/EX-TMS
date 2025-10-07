
package com.api.framework.mapper;

import com.api.framework.entity.FwCommonCode;
import com.api.framework.entity.FwCommonCodeDtl;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;

@Mapper
public interface CommCodeMapper {

    int  updateCommCode(FwCommonCode commonCode);
    int  updateCommCodeDtl(FwCommonCodeDtl commonCodeDtl);
}