package com.xingtong.dao;

import com.xingtong.model.User;

import java.util.List;

public interface UserDAO {

    //查询单个用户
    User findById(Integer id);

    //根据用户名来查询用户
    User findByUser(String name);

    //根据status查询
    List<User> findByStatus(boolean status);

    //查询所有用户
    List<User> findAllUser();

    //修改状态码
    boolean updateStatusById(Integer id,Boolean status);
    boolean updateStatusByUser(String user,Boolean status);

    //新增人员(返回新增的id)
    Integer insertUser(User user);
}
