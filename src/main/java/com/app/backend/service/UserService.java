package com.app.backend.service;

import com.app.backend.entity.User;
import jakarta.validation.constraints.Pattern;
import org.hibernate.validator.constraints.URL;

public interface UserService {
    User findByUserName(@Pattern(regexp = "^\\S{5,16}$") String username);

    void register(@Pattern(regexp = "^\\S{5,16}$") String username, @Pattern(regexp = "^\\S{5,16}$") String password);

    void infoUpdate(User user);

    void updateAvatar(@URL String avatarUrl);

    void updatePwd(String newPassword);
}
