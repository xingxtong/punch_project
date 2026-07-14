package com.xingtong.dao.impl;

import com.xingtong.config.DataBaseHikari;
import com.xingtong.exception.DataAccessException;
import com.xingtong.transactionManager.impl.TransactionManagerImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class BaseDAO {

    protected void releaseConnection(Connection connection) {
        try {
            if (TransactionManagerImpl.getConnectionThreadLocal() == null) {
                connection.close();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    protected Connection getConnection() {
        return DataBaseHikari.getConnection();
    }

    //修改Base
    public int executeUpdate(String sql, Object... parameters) {
        //获取连接
        Connection connection = getConnection();
        //预编译SQL
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql);) {
            //载入数据
            for (int i = 0; i < parameters.length; i++) {
                preparedStatement.setObject(i + 1, parameters[i]);
            }
            return preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("更新失败，SQL语句为：" + sql, e);
        } finally {
            releaseConnection(connection);
        }
    }

    //插入Base
    public Integer executeInsert(String sql, Object... parameters) {
        //获取连接
        Connection connection = getConnection();
        //预编译SQL
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);) {
            //载入数据
            for (int i = 0; i < parameters.length; i++) {
                preparedStatement.setObject(i + 1, parameters[i]);
            }
            preparedStatement.executeUpdate();
            //获取结果集
            try (ResultSet generatedKeys = preparedStatement.getGeneratedKeys();) {
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1);
                } else {
                    throw new DataAccessException("插入失败");
                }
            } catch (SQLException e) {
                throw new DataAccessException("获取主键失败", e);
            }
        } catch (SQLException e) {
            throw new DataAccessException("插入失败，SQL语句为：" + sql, e);
        } finally {
            releaseConnection(connection);
        }
    }

    //查询Base
    protected <T> List<T> selectAll(String sql, Object... parameters) {
        return null;
    }

}
