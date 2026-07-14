package com.xingtong.service.impl;

import com.xingtong.dao.PunchEverydayDAO;
import com.xingtong.dao.UserDAO;
import com.xingtong.dao.impl.PunchEverydayDAOImpl;
import com.xingtong.dao.impl.UserDAOImpl;
import com.xingtong.model.PunchEveryday;
import com.xingtong.model.User;
import com.xingtong.service.PunchService;
import com.xingtong.transactionManager.TransactionManager;
import com.xingtong.transactionManager.impl.TransactionManagerImpl;

import java.time.LocalDate;
import java.util.List;

public class PunchServiceImpl implements PunchService {
    //获取两个实体的DAO
    UserDAO userDAO;
    PunchEverydayDAO punchEverydayDAO;
    TransactionManager transactionManager = new TransactionManagerImpl();


    //空参构造
    public PunchServiceImpl() {
        userDAO = new UserDAOImpl();
        punchEverydayDAO = new PunchEverydayDAOImpl();
    }

    //删除旧记录
    @Override
    public boolean deleteOldRecode() {
        return punchEverydayDAO.deleteByDate(LocalDate.now().minusDays(2));
    }

    //插入今天的所有用户
    @Override
    public boolean initializeTodayPunch() {
        List<User> allUser = userDAO.findAllUser();     //获取所有用户
        if (allUser == null) {
            return false;
        }
        int s = allUser.size();                           //获取用户个数
        PunchEveryday punchEveryday = null;

        //开启事务
        transactionManager.beginTransaction();

        try{
            //根据用户表来初始化
            for (int i = 0; i < s; i++) {
                punchEveryday = new PunchEveryday(allUser.get(i).getId());
                punchEverydayDAO.insert(punchEveryday);
            }
            transactionManager.commitTransaction();
            return true;
        } catch(Exception e){
            transactionManager.rollbackTransaction();
            return false;
        }

    }

    //更新记录
    @Override
    public boolean updateOnePunch(PunchEveryday punchEveryday) {
        return punchEverydayDAO.updatePunch(punchEveryday);
    }


}
