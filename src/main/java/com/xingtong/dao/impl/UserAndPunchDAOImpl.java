package com.xingtong.dao.impl;

import com.xingtong.config.DataBaseHikari;
import com.xingtong.dao.UserAndPunchDAO;
import com.xingtong.exception.DataAccessException;
import com.xingtong.model.PunchEveryday;
import com.xingtong.model.UserAndPunch;
import com.xingtong.transactionManager.impl.TransactionManagerImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class UserAndPunchDAOImpl extends BaseDAO implements UserAndPunchDAO {

    public List<UserAndPunch> findUserAndPunch(boolean status, LocalDate date){

        //创建列表
        List<UserAndPunch> list=new ArrayList<>();

        //获取连接
        Connection connection = DataBaseHikari.getConnection();
        //预编译SQL
        try (PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM punch_everyday pe INNER JOIN user u ON pe.user_id=u.id WHERE u.status=? AND pe.create_time >=? AND pe.create_time < ?");) {
            preparedStatement.setBoolean(1,status);
            preparedStatement.setObject(2,date);
            preparedStatement.setObject(3,date.plusDays(1));
            //获取结果集
            try (ResultSet resultSet = preparedStatement.executeQuery();) {
                UserAndPunch userAndPunch=null;
                //把结果集中的数据传入UserAndPunch对象中
                while(resultSet.next()){
                    userAndPunch=new UserAndPunch(
                            resultSet.getInt("user_id"),
                            resultSet.getString("username"),
                            resultSet.getBoolean("status"),
                            resultSet.getBoolean("task"),
                            resultSet.getBoolean("screenshot"),
                            resultSet.getBoolean("pull"),
                            resultSet.getDate("create_time").toLocalDate(),
                            resultSet.getBoolean("is_leave"));
                    list.add(userAndPunch);
                }
                return list;
            } catch (SQLException e) {
                throw new DataAccessException("联合查询结果获取失败", e);
            }
        } catch (SQLException e) {
            throw new DataAccessException("联合查询失败", e);
        } finally {
            releaseConnection(connection);
        }
    }

}
