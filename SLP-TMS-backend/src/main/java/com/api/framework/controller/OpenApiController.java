package com.api.framework.controller;


import com.api.framework.entity.FwAttach;
import com.api.framework.service.FwAttachService;
import com.api.framework.service.MinioService;
import io.minio.errors.MinioException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/open")
public class OpenApiController {

    @Autowired
    MinioService minioService;

    @Autowired
    FwAttachService fwAttachService;


    Logger logger = LoggerFactory.getLogger(OpenApiController.class);

    @PostMapping("/upload")
    public HashMap<String, Object> openUploadFile(@RequestParam("fileList") List<MultipartFile> fileList, @RequestParam("id") String id, @RequestParam("reqId") String reqId) throws IOException, MinioException {
        return minioService.openAsUploadFiles(fileList, id, reqId);
    }

    @GetMapping(path = "/get/{filename}")
    public HashMap<String,Object>uploadFile(@PathVariable String filename) throws IOException {
        return fwAttachService.selectGroupKeyByFileList(filename);
    }



    @GetMapping(path = "/view/{filename}")
    public ResponseEntity<ByteArrayResource> fileView(@PathVariable String filename) {
        try {
            byte[] data = minioService.getFileView(filename);
            if (data == null || data.length == 0) {
                return ResponseEntity.notFound().build();
            }

            ByteArrayResource resource = new ByteArrayResource(data);

            return ResponseEntity
                    .ok()
                    .contentLength(data.length)
                    .header("Content-type", "application/octet-stream")
                    .header("Content-disposition", "attachment; filename=\"" + filename + "\"")
                    .body(resource);

        } catch (Exception e) {
            logger.error("예상치 못한 오류 발생: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping(path = "/get/group/url/{filename}")
    public HashMap<String,Object>getFileUrl(@PathVariable String filename) throws IOException {
        return fwAttachService.selectGroupKeyByFileList(filename);
    }




}
