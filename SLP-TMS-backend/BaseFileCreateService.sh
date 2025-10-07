#!/bin/bash

# 기본 경로 설정
BASE_PATH="./src/main/java/com/api/biz"

for entity_file in src/main/java/com/api/biz/entity/*.java; do
    filename=$(basename "$entity_file" .java)

    # 파일 이름의 끝 2자리가 'Id'인지 확인 (Id 엔티티는 제외)
    if [[ "$filename" =~ Id$ ]]; then
        echo "Skipping ${filename} because it ends with 'Id'"
        continue
    fi

    service_name="${filename}Service"
    repository_name="${filename}Repository"
    service_file="src/main/java/com/api/biz/service/${service_name}.java"

    # Service 생성
    echo "package com.api.biz.service;

import com.api.biz.entity.${filename};
import com.api.biz.repository.${repository_name};  // Repository 임포트 추가
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ${service_name} {

    @Autowired
    private final ${filename}Repository repo;

    public List<${filename}> findAll() {
        // TODO: 구현 필요
        return null;
    }

    public Optional<${filename}> findById(Long id) {
        // TODO: 구현 필요
        return Optional.empty();
    }

    public ${filename} save(${filename} entity) {
        // TODO: 구현 필요
        return null;
    }

    public void deleteById(Long id) {
        // TODO: 구현 필요
    }
}" > "$service_file"

    echo "✅ Service 생성: $service_file"

done
