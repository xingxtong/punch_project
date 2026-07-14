package com.xingtong.service;

import com.xingtong.model.User;
import com.xingtong.model.UserAndPunch;

import java.time.LocalDate;
import java.util.List;

public interface UserService {
    //更新用户的status
    boolean updateStatus(Integer id,Boolean status);
    boolean updateStatus(String username,Boolean status);

    //获取某个用户
    User findUser(Integer id);
    User findUser(String username);

    //获取所有用户
    List<User> findAllUser();

    //获取表联合的结果
    List<UserAndPunch> findUAP(boolean status, LocalDate date);
}
