#!/bin/bash

# 기본 경로 설정
BASE_PATH="./src/main/java/com/api/seller"

# 폴더 목록
FOLDERS=(
    "a4001"
    "a4002"
    "a4003"
    "a4004"
    "a4005"
    "a4006"
    "b4001"
    "b4002"
    "c4001"
    "c4002"
    "c4003"
    "c4004"
    "c4005"
    "c4006"
    "d4001"
    "d4002"
    "d4003"
    "d4004"
    "d4005"
    "d4001"
    "e4001"
    "f4001"
    "g4001"
    "g4002"
    "g4003"
)

for folder in "${FOLDERS[@]}"
do
    # 폴더 생성
    mkdir -p "$BASE_PATH/$folder"
    
    # 대문자로 시작하는 클래스명 생성
    CLASS_NAME="$(tr '[:lower:]' '[:upper:]' <<< ${folder:0:1})${folder:1}"
    
    # Controller 파일 생성
    cat > "$BASE_PATH/$folder/${CLASS_NAME}Controller.java" << EOF
package com.api.seller.$folder;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.HashMap;

@Controller
@RequestMapping("/$folder")
public class ${CLASS_NAME}Controller {
    ${CLASS_NAME}Service ${folder}Service;

    @PostMapping("/test")
    public HashMap<String, Object> test(@RequestParam HashMap<String, Object> param) {
        return param;
    };
}
EOF

    # Service 파일 생성
    cat > "$BASE_PATH/$folder/${CLASS_NAME}Service.java" << EOF
package com.api.seller.$folder;

import org.springframework.stereotype.Service;

@Service
public class ${CLASS_NAME}Service {
}
EOF

done