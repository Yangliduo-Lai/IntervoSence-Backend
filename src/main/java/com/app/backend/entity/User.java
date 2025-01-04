package com.app.backend.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class User {

    @NotNull
    private Integer userId;
    private String username;
    @JsonIgnore
    private String password;
    private LocalDateTime createdTime;
    private LocalDateTime updatedTime;
    private String avatar;
    @NotEmpty
    @Pattern(regexp = "^\\S{1,10}$")
    private String nickname;
    @NotEmpty
    @Pattern(regexp = "^\\S{1,100}$")
    private String signature;
}
