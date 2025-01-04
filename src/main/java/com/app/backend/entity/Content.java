package com.app.backend.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Content {
    private Integer contentId;
    private String content;
    private LocalDateTime createdTime;
}
