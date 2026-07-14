package com.xingtong.dao;

import com.xingtong.model.PunchEveryday;

import java.time.LocalDate;
import java.util.List;

public interface PunchEverydayDAO {
    //查询某个人的打卡情况
    PunchEveryday findByUserIdAndDate(Integer userId,LocalDate date);

    //查询所有人的打卡情况
    List<PunchEveryday> findAllByDate(LocalDate date);

    //插入某个人的打卡情况(默认今天的打卡情况)
    Integer insert(PunchEveryday punchEveryday);

    //修改某个人的打卡情况
    boolean updatePunch(PunchEveryday record);

    //删除前天的打卡情况
    boolean deleteByDate(LocalDate date);
}
