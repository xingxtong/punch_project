package com.xingtong.dao.impl;

import com.xingtong.config.DataBaseHikari;
import com.xingtong.dao.UserDAO;
import com.xingtong.exception.DataAccessException;
import com.xingtong.model.User;
import com.xingtong.transactionManager.impl.TransactionManagerImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDAOImpl extends BaseDAO implements UserDAO {

    @Override
    public User findById(Integer id) {
        //判断是否为空
        if (id == null) {
            return null;
        }
        //获取连接
        Connection connection = DataBaseHikari.getConnection();
        try (PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM user WHERE id=?")) {
            //填充SQL语句
            preparedStatement.setInt(1, id);
            //获取结果
            try (ResultSet resultSet = preparedStatement.executeQuery();) {
                //创建user
                User user = null;
                //填充User对象
                if (resultSet.next()) {
                    user = new User();
                    user.setId(id);
                    user.setUserName(resultSet.getString("username"));
                    user.setStatus(resultSet.getBoolean("status"));
                }
                return user;
            } catch (SQLException e) {
                throw new DataAccessException("结果获取失败", e);
            }
        } catch (SQLException e) {
            throw new DataAccessException("查询失败id为：" + id, e);
        } finally {
            if(TransactionManagerImpl.getConnectionThreadLocal()==null){
                try {
                    connection.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    @Override
    public User findByUser(String name) {
        //判断是否为空
        if (name == null) {
            return null;
        }
        Connection connection = DataBaseHikari.getConnection();
        //获取连接
        try (PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM user WHERE username=?")) {
            //填充SQL语句
            preparedStatement.setString(1, name);
            //获取结果
            try (ResultSet resultSet = preparedStatement.executeQuery();) {
                //创建user
                User user = null;
                //填充User对象
                if (resultSet.next()) {
                    user = new User();
                    user.setId(resultSet.getInt("id"));
                    user.setUserName(name);
                    user.setStatus(resultSet.getBoolean("status"));
                }
                return user;
            } catch (SQLException e) {
                throw new DataAccessException("获取结果失败", e);
            }
        } catch (SQLException e) {
            throw new DataAccessException("查询失败username为:" + name, e);
        } finally {
            if(TransactionManagerImpl.getConnectionThreadLocal()==null){
                try {
                    connection.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    @Override
    public List<User> findByStatus(boolean status) {
        List<User> userList = new ArrayList<>();
        //获取连接
        Connection connection = DataBaseHikari.getConnection();
        try (PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM user WHERE status=?")) {
            //获取结果
            preparedStatement.setBoolean(1, status);
            try (ResultSet resultSet = preparedStatement.executeQuery();) {
                //填充User对象,并填入列表
                User user = null;
                while (resultSet.next()) {
                    user = new User(resultSet.getInt("id"), resultSet.getString("username"), resultSet.getBoolean("status"));
                    userList.add(user);
                }
            } catch (SQLException e) {
                throw new DataAccessException("获取结果失败", e);
            }
        } catch (SQLException e) {
            throw new DataAccessException("查询失败", e);
        } finally {
            if(TransactionManagerImpl.getConnectionThreadLocal()==null){
                try {
                    connection.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return userList;
    }

    @Override
    public List<User> findAllUser() {
        List<User> userList = new ArrayList<>();
        //获取连接
        Connection connection = DataBaseHikari.getConnection();

        try (PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM user")) {
            //获取结果
            try (ResultSet resultSet = preparedStatement.executeQuery();) {
                //填充User对象,并填入列表
                User user = null;
                while (resultSet.next()) {
                    user = new User(resultSet.getInt("id"), resultSet.getString("username"), resultSet.getBoolean("status"));
                    userList.add(user);
                }
            } catch (SQLException e) {
                throw new DataAccessException("获取结果失败", e);
            }
        } catch (SQLException e) {
            throw new DataAccessException("查询失败", e);
        }finally {
            if(TransactionManagerImpl.getConnectionThreadLocal()==null){
                try {
                    connection.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return userList;
    }

    @Override
    public boolean updateStatusById(Integer id, Boolean status) {
        //判断是否为空
        if (id == null) {
            return false;
        }
        int i = executeUpdate("UPDATE user SET status=? WHERE id=?;", status, id);
        return i>0;
    }

    @Override
    public boolean updateStatusByUser(String user, Boolean status) {
        //判断是否为空
        if (user == null) {
            return false;
        }
        int i1 = executeUpdate("UPDATE user SET status=? WHERE username=?;", status, user);
        return i1>0;
    }

    @Override
    public Integer insertUser(User user) {
        //判断是否为空
        if (user == null) {
            throw new DataAccessException("传入对象:User为空");
        }
        return executeInsert("INSERT INTO user(username,status) VALUES (?,?)",
                user.getUserName(),
                user.getStatus());
    }
}
