package com.example.socar_v1.yjw.service;

import com.example.socar_v1.yjw.entity.AnalysisRequest;
import com.example.socar_v1.yjw.entity.UploadedImage;
import com.example.socar_v1.yjw.repository.AnalysisRequestRepository;
import com.example.socar_v1.yjw.repository.UploadedImageRepository;
import com.example.socar_v1.yjw.dto.AnalysisResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CarService {

    private final UploadedImageRepository uploadedImageRepository;
    private final AnalysisRequestRepository analysisRequestRepository;

    // 사진이 저장될 실제 경로 (폴더가 미리 생성되어 있어야 함)
    private final String uploadPath = "C:/nacha_uploads/";

    @Transactional
    public Long processUpload(MultipartFile file) {
        // 1. 폴더 없으면 생성
        File folder = new File(uploadPath);
        if (!folder.exists()) folder.mkdirs();

        // 2. 파일명 중복 방지를 위한 UUID 생성
        String originalFilename = file.getOriginalFilename();
        String storedFilename = UUID.randomUUID().toString() + "_" + originalFilename;
        String fullPath = uploadPath + storedFilename;

        try {
            // 3. 물리적 파일 저장
            file.transferTo(new File(fullPath));

            // 4. DB 저장: uploaded_images 테이블
            UploadedImage image = new UploadedImage();
            image.setOriginalFilename(originalFilename);
            image.setStoredFilename(storedFilename);
            image.setStoredPath(fullPath);
            image.setUploadedAt(LocalDateTime.now());
            uploadedImageRepository.save(image);

            // 5. DB 저장: analysis_requests 테이블 (초기 상태 PENDING)
            AnalysisRequest request = new AnalysisRequest();
            request.setImage(image);
            request.setStatus(AnalysisRequest.Status.PENDING);
            request.setRequestedAt(LocalDateTime.now());
            analysisRequestRepository.save(request);

            // 생성된 requestId 반환
            return request.getRequestId();

        } catch (IOException e) {
            throw new RuntimeException("파일 저장 중 에러 발생: " + e.getMessage());
        }
    }

    // 분석 결과 조회를 위한 메서드 추가
    @Transactional(readOnly = true)
    public AnalysisResponseDto getAnalysisStatus(Long requestId) {
        AnalysisRequest request = analysisRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("해당 요청을 찾을 수 없습니다: " + requestId));

        return new AnalysisResponseDto(
                request.getRequestId(),
                request.getStatus().toString(),
                request.getImage().getStoredPath()
        );
    }
}