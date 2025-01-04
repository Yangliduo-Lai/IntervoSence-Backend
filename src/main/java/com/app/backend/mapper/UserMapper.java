package com.app.backend.mapper;

import com.app.backend.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface UserMapper {

    //根据用户名查询用户
    @Select("select * from user where username=#{username}")
    User findByUsername(String username);

    @Insert("insert into user(username,password,createdTime,updatedTime,)" +
            "values(#{username},#{password},now(),now())")
    void add(String username, String md5String);

    @Update("update user set nickname=#{nickname},updatedTime=#{updatedTime},signature=#{signature} where userId=#{userId}")
    void infoUpdate(User user);

    @Update("update user set avatar=#{avatarUrl},updatedTime=now() where userId = #{userId}")
    void updateAvatar(String avatarUrl, Integer userId);

    @Update("update user set password=#{password},updatedTime=now() where userId = #{userid}")
    void updatePwd(String md5String, Integer userId);
}
