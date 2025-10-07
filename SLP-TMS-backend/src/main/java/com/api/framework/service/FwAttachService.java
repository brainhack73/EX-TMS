package com.api.framework.service;

import com.api.framework.entity.FwAttach;
import com.api.framework.repository.FwAttachRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FwAttachService {
    @Autowired
    FwAttachRepository fwAttachRepository;

    @Autowired
    MinioService minioService;


    Logger logger = LoggerFactory.getLogger(FwAttachService.class);

    public HashMap<String,Object> selectGroupKeyByFileList(String fileKey) {
        HashMap<String,Object> result = new HashMap<>();
        result.put("message","FAIL");
        logger.info("############# selectGroupKeyByFileList {}", fileKey);
        fileKey = "GROUP-"+fileKey;
        try {
            if (fileKey != null) {
                // GROUP-으로 시작하는 경우 처리
                List<FwAttach> fwAttachList = fwAttachRepository.findByGroupKey(fileKey);
                for (FwAttach fwAttach : fwAttachList) {
                    fwAttach.setFilePath(minioService.getPresignedUrl(fwAttach.getFilePath(), 60000));
                }

                result.put("message","SUCCESS");
                result.put("files", fwAttachList);
            }
        }catch (Exception e){
            result.put("message","FAIL");
            e.printStackTrace();
        }
        return result;

    }




}
