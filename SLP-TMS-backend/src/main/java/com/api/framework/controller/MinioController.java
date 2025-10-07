package com.api.framework.controller;

import com.api.config.MinioConfig;
import com.api.framework.service.FwAttachService;
import com.api.framework.service.MinioService;
import com.api.framework.dto.MinioDeleteRequestDto;
import io.minio.errors.ErrorResponseException;
import io.minio.errors.MinioException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.Valid;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/fapi")
public class MinioController {

    @Autowired
    private MinioService minioService;

    @Autowired
    private FwAttachService fwAttachService;

    Logger logger = LoggerFactory.getLogger(MinioController.class);

    @PostMapping("/upload")
    public HashMap<String, Object> uploadFile(@RequestParam("file") List<MultipartFile> files, Authentication authentication, @RequestHeader("site-id") String siteId) throws IOException, MinioException {
        String name = authentication.getName();

        if (files.size() > 1) {
            // 여러 파일이 업로드됨: 여러 파일을 처리하는 메소드 호출
            return minioService.uploadFiles(files, name);
        } else if (files.size() == 1) {
            // 하나의 파일만 업로드됨: 하나의 파일을 처리하는 메소드 호출
            return minioService.uploadFile(files.get(0), name);
        } else {
            // 파일이 없으면 오류 처리
            throw new IllegalArgumentException("No files uploaded");
        }
    }



    @GetMapping(path = "/download/{filename}")
    public ResponseEntity<ByteArrayResource> uploadFile(@PathVariable String filename) throws IOException {
        byte[] data = minioService.getFile(filename);
        ByteArrayResource resource = new ByteArrayResource(data);

        return ResponseEntity
                .ok()
                .contentLength(data.length)
                .header("Content-type", "application/octet-stream")
                .header("Content-disposition", "attachment; filename=\"" + filename + "\"")
                .body(resource);

    }

    @GetMapping(path = "/welder/img/{filename}")
    public ResponseEntity<ByteArrayResource> welderImgeFile(@PathVariable String filename) throws IOException {
        byte[] data = minioService.getFile(filename);
        ByteArrayResource resource = new ByteArrayResource(data);

        return ResponseEntity
                .ok()
                .contentLength(data.length)
                .header("Content-type", "application/octet-stream")
                .header("Content-disposition", "attachment; filename=\"" + filename + "\"")
                .body(resource);

    }

    @PostMapping("/delete")
    public HashMap<String, Object> deleteFileOrGroup(@Valid @RequestBody MinioDeleteRequestDto param) {
        try {
            HashMap<String, Object> paramMap = new HashMap<>();
            paramMap.put("groupKey", param.getGroupKey());
            return minioService.deleteFileOrGroup(paramMap);
        } catch (MinioException e) {
            HashMap<String, Object> result = new HashMap<>();
            result.put("message", "Error deleting: " + e.getMessage());
            return result;
        }
    }



}
