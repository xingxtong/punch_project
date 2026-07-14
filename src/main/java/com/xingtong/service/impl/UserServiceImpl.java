package com.xingtong.service.impl;

import com.xingtong.dao.PunchEverydayDAO;
import com.xingtong.dao.UserAndPunchDAO;
import com.xingtong.dao.UserDAO;
import com.xingtong.dao.impl.PunchEverydayDAOImpl;
import com.xingtong.dao.impl.UserAndPunchDAOImpl;
import com.xingtong.dao.impl.UserDAOImpl;
import com.xingtong.model.User;
import com.xingtong.model.UserAndPunch;
import com.xingtong.service.UserService;

import java.time.LocalDate;
import java.util.List;

public class UserServiceImpl implements UserService {

    //获取实例DAO
    UserDAO userDAO;
    PunchEverydayDAO punchEverydayDAO;
    UserAndPunchDAO userAndPunchDAO;

    public UserServiceImpl(){
        userDAO=new UserDAOImpl();
        punchEverydayDAO=new PunchEverydayDAOImpl();
        userAndPunchDAO=new UserAndPunchDAOImpl();
    }

    @Override
    public boolean updateStatus(Integer id, Boolean status) {
        return userDAO.updateStatusById(id,status);
    }

    @Override
    public boolean updateStatus(String username, Boolean status) {
        return userDAO.updateStatusByUser(username,status);
    }

    @Override
    public User findUser(Integer id) {
        return userDAO.findById(id);
    }

    @Override
    public User findUser(String username) {
        return userDAO.findByUser(username);
    }

    @Override
    public List<User> findAllUser() {
        return userDAO.findAllUser();
    }

    @Override
    public List<UserAndPunch> findUAP(boolean status, LocalDate date) {
        return userAndPunchDAO.findUserAndPunch(status,date);
    }
}
