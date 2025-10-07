package com.api.framework.service;

import com.api.framework.dto.FwBoardDtDto;
import com.api.framework.entity.FwAttach;
import com.api.framework.repository.FwAttachRepository;
import com.api.utils.Utils;
import io.minio.*;
import io.minio.errors.MinioException;
import io.minio.http.Method;
import io.minio.messages.Item;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.IOUtils;


@Service
public class MinioService {

    @Autowired
    private MinioClient minioClient;

    @Value("${minio.bucket-name}")
    private String bucketName;

    @Autowired
    private FwAttachRepository fwattachRepository;


    Logger logger = LoggerFactory.getLogger(MinioService.class);


    // 파일 업로드 메소드
    public HashMap<String, Object> uploadFile(MultipartFile file, String userid) throws IOException, MinioException {
        HashMap<String, Object> result = new HashMap<>();

        try {
            // ✅ [GS 보안 강화] 파일명 검증 (허용 문자 + 확장자)
            String originalFilename = file.getOriginalFilename();
            if (originalFilename == null ||
                    !originalFilename.matches("^[a-zA-Z0-9._-]+\\.(jpg|png|pdf|docx)$")) {
                throw new SecurityException("허용되지 않은 파일명 또는 확장자");
            }

            // ✅ [GS 보안 강화] MIME 타입 검증
            List<String> allowedMimeTypes = Arrays.asList(
                    "image/jpeg", "image/png", "application/pdf",
                    "application/vnd.openxmlformats-officedocument.wordprocessingml.document");
            if (!allowedMimeTypes.contains(file.getContentType())) {
                throw new SecurityException("허용되지 않은 파일 형식");
            }

            // ✅ [GS 보안 강화] 파일 크기 제한 (10MB 이하 예시)
            if (file.getSize() > 10 * 1024 * 1024) {
                throw new SecurityException("허용된 최대 파일 크기를 초과했습니다.");
            }

            // 기존 로직 유지
            String today = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd"));
            String objectName = today + "/" + file.getOriginalFilename();
            InputStream fileInputStream = file.getInputStream();

            PutObjectArgs args = PutObjectArgs.builder()
                    .bucket(bucketName)
                    .object(objectName)
                    .stream(fileInputStream, file.getSize(), -1)
                    .contentType(file.getContentType())
                    .build();

            ObjectWriteResponse response = minioClient.putObject(args);
            logger.info("File uploaded successfully. ETag: {}", response.etag());

            String fileKey = Utils.getCustomId("FILE");

            FwAttach fwattach = FwAttach.builder()
                    .fileKey(fileKey)
                    .fileName(file.getOriginalFilename())
                    .filePath(objectName)
                    .isDelete("N")
                    .frstUsrId(userid)
                    .size(file.getSize())
                    .build();

            fwattachRepository.save(fwattach);
            result.put("fileKey", fileKey);
            result.put("message", "SUCCESS");

        } catch (SecurityException se) {
            logger.warn("보안 검증 실패: {}", se.getMessage());
            result.put("message", se.getMessage());
        } catch (Exception e) {
            logger.error("파일 업로드 실패: {}", e.getMessage());
            result.put("message", "파일 업로드 중 오류 발생");
        }

        return result;
    }







    public HashMap<String, Object> uploadFiles(List<MultipartFile> files, String userid) throws IOException, MinioException {
        // 결과를 담을 Map 객체
        HashMap<String, Object> result = new HashMap<>();

        String groupKey = Utils.getCustomId("GROUP");

        // 각 파일을 처리
        for (MultipartFile file : files) {
            // 날짜를 'YYYY/MM/DD' 형식으로 가져오기
            String today = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd"));

            // 파일의 원래 이름을 포함한 경로 생성 (예: 2025/02/17/myfile.txt)
            String objectName = today + "/" + file.getOriginalFilename();

            // 파일의 InputStream 가져오기
            InputStream fileInputStream = file.getInputStream();

            // PutObjectArgs를 사용하여 MinIO에 파일 업로드
            PutObjectArgs args = PutObjectArgs.builder()
                    .bucket(bucketName)
                    .object(objectName)  // 날짜별 경로 포함
                    .stream(fileInputStream, file.getSize(), -1)
                    .contentType(file.getContentType())
                    .build();

            // 업로드 후 응답 처리
            ObjectWriteResponse response = null;
            try {
                response = minioClient.putObject(args);
                logger.info("File uploaded successfully. ETag: {}", response.etag());

                String fileKey = Utils.getCustomId("FILE");

                FwAttach fwattach = FwAttach.builder()
                        .fileKey(fileKey)
                        .fileName(file.getOriginalFilename())
                        .filePath(objectName)
                        .isDelete("N")
                        .frstUsrId(userid)
                        .groupKey(groupKey)
                        .size(file.getSize())
                        .build();

                // 파일 정보 저장
                fwattachRepository.save(fwattach);

                // 결과에 각 파일의 key를 저장

            } catch (InvalidKeyException e) {
                result.put(file.getOriginalFilename(), "Invalid access key");
            } catch (NoSuchAlgorithmException e) {
                result.put(file.getOriginalFilename(), "Algorithm not found");
            }
        }
        result.put("groupKey", groupKey);
        // 모든 파일 처리 후 결과 반환
        return result;
    }

    public HashMap<String, Object> uploadFiles(MultipartFile[] files, String userid, String boardId, FwBoardDtDto param) throws IOException {
        HashMap<String, Object> result = new HashMap<>();
        String groupKey = Utils.getCustomId("GROUP");

        List<String> uploadedFileKeys = new ArrayList<>();
        List<String> errorFiles = new ArrayList<>();

        for (MultipartFile file : files) {
            try {
                String fileKey = Utils.getCustomId("FILE");

                String today = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd"));
                String objectName = today + "/" + boardId + "/" + fileKey;
                InputStream fileInputStream = file.getInputStream();

                PutObjectArgs args = PutObjectArgs.builder()
                        .bucket(bucketName)
                        .object(objectName)
                        .stream(fileInputStream, file.getSize(), -1)
                        .contentType(file.getContentType())
                        .build();

                minioClient.putObject(args);
                logger.info("File '{}' uploaded successfully.", file.getOriginalFilename());

                FwAttach fwattach = FwAttach.builder()
                        .fileKey(fileKey)
                        .fileName(file.getOriginalFilename())
                        .filePath(objectName)
                        .isDelete("N")
                        .frstUsrId(userid)
                        .groupKey(groupKey)
                        .size(file.getSize())
                        .comCd(param.getComCd())
                        .houseCd(param.getHouseCd())
                        .build();

                fwattachRepository.save(fwattach);

                uploadedFileKeys.add(fileKey);

            } catch (MinioException | IOException | InvalidKeyException | NoSuchAlgorithmException | IllegalArgumentException e) {
                logger.error("파일 '{}' 업로드 실패: {}", file.getOriginalFilename(), e.getMessage(), e);
                result.put(file.getOriginalFilename(), "업로드 실패: " + e.getMessage());
                errorFiles.add(file.getOriginalFilename());
            }
        }

        if (!uploadedFileKeys.isEmpty()) {
            result.put("fileKey", groupKey);  // 성공 시 그룹 키 반환
        }

        result.put("uploaded", uploadedFileKeys);
        result.put("errors", errorFiles);
        result.put("groupKey", groupKey);
        result.put("success", errorFiles.isEmpty());

        return result;
    }


    // 파일 목록 조회 메소드
    public List<String> listFiles() throws MinioException {
        // ListObjectsArgs로 객체 목록 요청
        ListObjectsArgs args = ListObjectsArgs.builder()
                .bucket(bucketName)
                .prefix("") // (선택사항) 특정 접두사로 필터링할 수 있음
                .maxKeys(100) // (선택사항) 반환할 최대 파일 개수
                .build();

        // MinIO에서 객체 목록을 가져온 후, 파일 이름을 리스트로 수집
        Iterable<Result<Item>> objects = minioClient.listObjects(args);

        // Result에서 Item 객체를 얻고 파일 이름을 리스트에 추가
        List<String> fileNames = new ArrayList<>();
        for (Result<Item> result : objects) {
            try {
                // Result에서 Item 객체 추출
                Item item = result.get();
                // 파일 이름을 파일 목록에 추가
                fileNames.add(item.objectName());
            } catch (Exception e) {
                // 예외 처리: 객체 처리 중 오류 발생 시 로깅
                e.printStackTrace();
            }
        }
        return fileNames;
    }

    // 파일 다운로드 (첨부파일 키를 이용해 DB에서 경로 조회 후 MinIO에서 다운로드)
    public byte[] getFile(String key) {
        try {
            // 파일 메타데이터 DB에서 조회
            Optional<FwAttach> attach = fwattachRepository.findById(key);

            if (attach.isPresent()) {
                FwAttach fileMetadata = attach.get();
                String filePath = fileMetadata.getFilePath();

                // MinIO에서 파일 다운로드
                GetObjectArgs args = GetObjectArgs.builder()
                        .bucket(bucketName)
                        .object(filePath)  // DB에서 조회한 경로
                        .build();

                InputStream obj = minioClient.getObject(args);

                byte[] content = IOUtils.toByteArray(obj);
                obj.close();
                return content;
            } else {
                throw new RuntimeException("File not found for the given key: " + key);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }




    public HashMap<String, Object> deleteFileOrGroup(HashMap<String, Object> param) throws MinioException {
        HashMap<String, Object> result = new HashMap<>();
        String key = param.get("groupKey").toString();

        if (key.startsWith("GROUP-")) {
            // 그룹 키 삭제: 그룹에 속한 모든 파일을 삭제

            // 해당 그룹에 속한 모든 파일 조회 (예시로 fileKey를 기준으로 찾음)
            List<FwAttach> files = fwattachRepository.findByGroupKey(key);

            if (files.isEmpty()) {
                result.put("message", "No files found for the group");
                return result;
            }

            try {
                // MinIO에서 파일 삭제
                for (FwAttach file : files) {
                    RemoveObjectArgs args = RemoveObjectArgs.builder()
                            .bucket(bucketName)
                            .object(file.getFilePath())  // 파일 경로
                            .build();
                    minioClient.removeObject(args);
                }

                // DB에서 파일 정보 삭제
                fwattachRepository.deleteAll(files);

                result.put("message", "Group and files deleted successfully");
                return result;
            } catch (Exception e) {
                result.put("message", "Error deleting group and files: " + e.getMessage());
                return result;
            }
        } else if (key.startsWith("FILE-")) {
            // 파일 키 삭제: 하나의 파일만 삭제

            // 파일 경로 조회
            FwAttach file = fwattachRepository.findByFileKey(key);

            if (file == null) {
                result.put("message", "File not found");
                return result;
            }

            try {
                // MinIO에서 파일 삭제
                RemoveObjectArgs args = RemoveObjectArgs.builder()
                        .bucket(bucketName)
                        .object(file.getFilePath())  // 파일 경로
                        .build();
                minioClient.removeObject(args);

                // DB에서 파일 정보 삭제
                fwattachRepository.delete(file);

                result.put("message", "File deleted successfully");
                return result;
            } catch (Exception e) {
                result.put("message", "Error deleting file: " + e.getMessage());
                return result;
            }
        } else {
            result.put("message", "Invalid key prefix");
            return result;
        }
    }




    public HashMap<String, Object> openAsUploadFiles(List<MultipartFile> files, String id, String reqId) throws IOException, MinioException {
        // 결과를 담을 Map 객체
        HashMap<String, Object> result = new HashMap<>();

        String groupKey = "GROUP-"+id;

        // 각 파일을 처리
        for (MultipartFile file : files) {
            // 날짜를 'YYYY/MM/DD' 형식으로 가져오기
            String today = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd"));

            // 파일의 원래 이름을 포함한 경로 생성 (예: 2025/02/17/AS/myfile.txt)
            String objectName = today + "/OPEN/" + file.getOriginalFilename();

            // 파일의 InputStream 가져오기
            InputStream fileInputStream = file.getInputStream();

            // PutObjectArgs를 사용하여 MinIO에 파일 업로드
            PutObjectArgs args = PutObjectArgs.builder()
                    .bucket(bucketName)
                    .object(objectName)  // 날짜별 경로 포함
                    .stream(fileInputStream, file.getSize(), -1)
                    .contentType(file.getContentType())
                    .build();

            // 업로드 후 응답 처리
            ObjectWriteResponse response = null;
            try {
                response = minioClient.putObject(args);
                logger.info("File uploaded successfully. ETag: {}", response.etag());

                String fileKey = Utils.getCustomId("FILE");

                FwAttach fwattach = FwAttach.builder()
                        .fileKey(fileKey)
                        .fileName(file.getOriginalFilename())
                        .filePath(objectName)
                        .isDelete("N")
                        .frstUsrId(reqId)
                        .groupKey(groupKey)
                        .size(file.getSize())
                        .build();

                // 파일 정보 저장
                fwattachRepository.save(fwattach);

                // 결과에 각 파일의 key를 저장
                result.put("groupKey", groupKey);
                result.put("message", "SUCCESS");
            } catch (InvalidKeyException e) {
                result.put(file.getOriginalFilename(), "Invalid access key");
                result.put("message", "FAIL");
            } catch (NoSuchAlgorithmException e) {
                result.put(file.getOriginalFilename(), "Algorithm not found");
                result.put("message", "FAIL");
            }
        }

        // 모든 파일 처리 후 결과 반환
        return result;
    }


    // 파일 다운로드 (첨부파일 키를 이용해 DB에서 경로 조회 후 MinIO에서 다운로드)
    public byte[] getFileView(String key) {
        try {
            // 파일 메타데이터 DB에서 조회
            FwAttach attach = fwattachRepository.findByFileKey(key);

            if (null != attach) {
                // MinIO에서 파일 다운로드
                GetObjectArgs args = GetObjectArgs.builder()
                        .bucket(bucketName)
                        .object(attach.getFilePath())  // DB에서 조회한 경로
                        .build();

                InputStream obj = minioClient.getObject(args);

                byte[] content = IOUtils.toByteArray(obj);
                obj.close();
                return content;
            } else {
                throw new RuntimeException("File not found for the given key: " + key);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }


    /**
     * MinIO 객체에 대한 사전 서명된 URL을 생성합니다.
     * @param objectName MinIO에 저장된 파일의 전체 경로 (예: "folder/image.jpg")
     * @param expirySeconds URL이 유효할 시간 (초 단위)
     * @return 사전 서명된 URL 문자열
     * @throws Exception MinIO 관련 오류 발생 시
     */
    @Cacheable(value = "presignedUrls", key = "#objectName + ':' + #expirySeconds")
    public String getPresignedUrl(String objectName, int expirySeconds) throws Exception {
        logger.info("Get presigned url for the given key: " + objectName);
        return minioClient.getPresignedObjectUrl(
                GetPresignedObjectUrlArgs.builder()
                        .method(Method.GET) // GET 메서드로 접근 (다운로드/열람)
                        .bucket(bucketName)
                        .object(objectName)
                        .expiry(expirySeconds, TimeUnit.SECONDS) // URL 유효 시간
                        .build()
        );
    }


}

