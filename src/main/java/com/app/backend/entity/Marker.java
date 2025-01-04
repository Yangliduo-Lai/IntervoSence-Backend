package com.app.backend.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Marker {
    private Integer markerId;
    private Integer videoId;
    private Integer commentId;
    private Integer contentId;
    private LocalDateTime createdTime;
    private Float time;
}
