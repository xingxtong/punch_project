package com.xingtong.dao;

import com.xingtong.model.UserAndPunch;

import java.time.LocalDate;
import java.util.List;

public interface UserAndPunchDAO {
    //获取两个表的联合查询结果
    List<UserAndPunch> findUserAndPunch(boolean status, LocalDate date);
}
