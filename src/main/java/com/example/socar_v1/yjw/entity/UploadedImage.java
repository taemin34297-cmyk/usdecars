package com.example.socar_v1.yjw.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "uploaded_images")
@Getter @Setter
public class UploadedImage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long imageId;

    private String originalFilename;
    private String storedFilename;
    private String storedPath;
    private LocalDateTime uploadedAt = LocalDateTime.now();
}