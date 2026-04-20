package com.example.socar_v1.yjw.upload;

import com.example.socar_v1.yjw.service.CarService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/car")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // 💡 리액트 연동을 위해 모든 접속 허용
public class CarController {
    private final CarService carService;

    @PostMapping("/upload")
    public Long upload(@RequestParam("file") MultipartFile file) {
        return carService.processUpload(file);
    }
}