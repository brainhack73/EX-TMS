package com.api.biz.rs.config;

import celest.core.mvc.stereotype.SqlManager;
import celest.core.paramaters.Params;
import org.apache.ibatis.session.SqlSession;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class RealSqlManager extends SqlManager {

    private final SqlSession sqlSession;

    public RealSqlManager(SqlSession sqlSession) {
        this.sqlSession = sqlSession;
    }

    @Override
    public Params selectGridParams(String table, String queryId, Params inParams) {
        List<Map<String, Object>> result = sqlSession.selectList(queryId, inParams);
        inParams.setParam("rows", result); // 결과를 Params에 담아서 반환
        return inParams;
    }
}