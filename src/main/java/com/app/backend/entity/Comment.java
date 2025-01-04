package com.app.backend.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Comment {
    private Integer commentId;
    private String content;
    private LocalDateTime createdTime;
}
