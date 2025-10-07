#!/bin/bash

# 기본 경로 설정
BASE_PATH="./src/main/java/com/api/biz"
BASE_PATH_MP="./src/main/resources/mybatis/mapper"


# 폴더 목록
FOLDERS=(
    "f1001" "f1002" "f1003" "f1004" "f1005" "f1006" "f1007" "f1008" "f1009" "f10010"
    "f10011" "f10012" "f10013" "f10014" "f10015" "f10016" "f10017"
    "a1001" "a1002" "a1003" "a1004" "a1005" "a1006"
    "b1001" "b1002" "b1003" "b1004" "b1005"
    "c1001" "c1002" "c1003"
    "d1001" "d1002" "d1003" "d1004" "d1005" "d1006"
    "e1001" "e1002" "e1003"
    "a2001" "a2002"
    "b2001" "b2002"
    "c2001" "c2002" "c2003"
    "d2001" "d2002" "d2003" "d2004" "d2005" "d2006" "d2007" "d2008" "d2009" "d20010"
    "d20011" "d20012" "d20013"
    "e2001" "e2002" "e2003" "e2004" "e2005" "e2006" "e2007" "e2008" "e2009" "e20010"
    "a3001" "a3002"
    "b3001" "b3002"
    "c3001" "c3002" "c3003"
    "d3001" "d3002" "d3003" "d3004" "d3005" "d3006"
)

for folder in "${FOLDERS[@]}"
do
    # 폴더 생성
    mkdir -p "$BASE_PATH/$folder"
    
    # 대문자로 시작하는 클래스명 생성
    CLASS_NAME="$(tr '[:lower:]' '[:upper:]' <<< ${folder:0:1})${folder:1}"
    
    # Controller 파일 생성
    cat > "$BASE_PATH/$folder/${CLASS_NAME}Controller.java" << EOF
package com.api.admin.$folder;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/$folder")
public class ${CLASS_NAME}Controller {

    @Autowired
    ${CLASS_NAME}Service service;

    @PostMapping("/test")
    public List<HashMap<String, Object>> test(@RequestParam HashMap<String, Object> param) {
        return service.select${CLASS_NAME}List(param);
    };
}
EOF

    # Service 파일 생성
    cat > "$BASE_PATH/$folder/${CLASS_NAME}Service.java" << EOF

package com.api.admin.$folder;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;

@Service
public class ${CLASS_NAME}Service {

  @Autowired
  ${CLASS_NAME}Mapper mapper;

  public List<HashMap<String, Object>> select${CLASS_NAME}List(HashMap<String, Object> param) {
        return mapper.select${CLASS_NAME}List(param);
    }
}
EOF

  # Mapper 파일 생성
    cat > "$BASE_PATH/$folder/${CLASS_NAME}Mapper.java" << EOF

package com.api.admin.$folder;

import org.apache.ibatis.annotations.Mapper;
import java.util.HashMap;
import java.util.List;

@Mapper
public interface ${CLASS_NAME}Mapper {
    List<HashMap<String, Object>> select${CLASS_NAME}List(HashMap<String, Object> param);
}

EOF

  # Mapper XML 파일 생성
    cat > "$BASE_PATH_MP/${CLASS_NAME}-mapper.xml" << EOF
<?xml version="1.0" encoding="UTF-8" ?>
<!DOCTYPE mapper PUBLIC "-//mybatis.org//DTD Mapper 3.0//EN" "http://mybatis.org/dtd/mybatis-3-mapper.dtd">
<mapper namespace="com.api.admin.$folder.${CLASS_NAME}Mapper">

    <select id="select${CLASS_NAME}List" resultType="java.util.HashMap">
        SELECT * FROM ${folder} WHERE 1=1
        <if test="param != null">
            <!-- 여기에 동적 쿼리 추가 가능 -->
            <foreach collection="param" item="key" separator="AND">
                ${key} = #{param[key]}
            </foreach>
        </if>
    </select>

</mapper>
EOF

done
