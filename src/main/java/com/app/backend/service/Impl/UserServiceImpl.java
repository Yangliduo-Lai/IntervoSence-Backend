package com.app.backend.service.Impl;

import com.app.backend.entity.User;
import com.app.backend.mapper.UserMapper;
import com.app.backend.service.UserService;
import com.app.backend.utils.Md5Util;
import com.app.backend.utils.ThreadLocalUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;


    @Override
    public User findByUserName(String username) {
        return userMapper.findByUsername(username);
    }

    @Override
    public void register(String username, String password) {
        String md5String = Md5Util.getMD5String(password);
        userMapper.add(username,md5String);
    }

    @Override
    public void infoUpdate(User user) {
        user.setUpdatedTime(LocalDateTime.now());
        userMapper.infoUpdate(user);
    }

    @Override
    public void updateAvatar(String avatarUrl) {
        Map<String,Object> map = ThreadLocalUtil.get();
        Integer userId = (Integer) map.get("id");
        userMapper.updateAvatar(avatarUrl,userId);
    }

    @Override
    public void updatePwd(String password) {
        Map<String,Object> map = ThreadLocalUtil.get();
        Integer userId = (Integer) map.get("id");
        userMapper.updatePwd(Md5Util.getMD5String(password), userId);
    }
}
