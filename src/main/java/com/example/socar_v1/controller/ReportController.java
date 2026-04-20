// src/main/java/com/example/socar_v1/controller/ReportController.java

package com.example.socar_v1.controller;

import com.example.socar_v1.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class ReportController {

    @Autowired
    private ReportService reportService;

    // 🌟 분석 요청: 이제 JSON이 아니라 Multipart(파일)를 받음!
    @PostMapping(value = "/analyze", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Map<String, Object> getAnalysisReport(
            @RequestParam(value = "image", required = false) MultipartFile image
    ) {
        // 파일 수신 로그 확인용
        if (image != null) {
            System.out.println("AI 분석 요청 파일 확인: " + image.getOriginalFilename());
        }

        // 실제 분석은 나중에 AI 모델이 하겠지만, 지금은 흐름을 위해 가짜 데이터 리턴!
        return reportService.analyzeCarDamage(null);
    }

    @GetMapping("/history")
    public Map<String, Object> getHistoryList(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        return reportService.getUserHistory(page, size);
    }
}