package com.xingtong.service;

import com.xingtong.model.PunchEveryday;

public interface PunchService {
    //清空昨天的打卡情况
    boolean deleteOldRecode();

    //初始化今天的打卡
    boolean initializeTodayPunch();

    //更新某人打卡情况
    boolean updateOnePunch(PunchEveryday punchEveryday);                //根据id更新某个人的打卡情况

    //
}
