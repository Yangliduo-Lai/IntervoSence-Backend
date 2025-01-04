package com.app.backend.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Video {
    private Integer videoId;
    private String title;
    private Integer userId;
    private LocalDateTime createdTime;
    private String url;
}
