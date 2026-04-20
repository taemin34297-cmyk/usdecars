package com.example.socar_v1.dto;

import java.util.List;
import lombok.Data; // Lombok 쓰고 있다면

@Data
public class CarAnalysisRequest {
    private List<String> images;
}