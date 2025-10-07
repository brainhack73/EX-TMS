#!/bin/bash

# 기본 경로 설정
BASE_PATH="./src/main/java/com/api/biz"

for entity_file in src/main/java/com/api/biz/entity/*.java; do
    filename=$(basename "$entity_file" .java)

    # 파일 이름의 끝 2자리가 'Id'인지 확인
    if [[ "$filename" =~ Id$ ]]; then
        echo "Skipping ${filename} because it ends with 'Id'"
        continue
    fi

    repository_name="${filename}Repository"
    output_file="src/main/java/com/api/biz/repository/${repository_name}.java"

    echo "package com.api.biz.repository;

    import com.api.biz.entity.${filename};
    import org.springframework.data.jpa.repository.JpaRepository;
    import org.springframework.stereotype.Repository;


    @Repository
    public interface ${repository_name} extends JpaRepository<${filename}, ${filename}Id> {




    }" > "$output_file"
done
