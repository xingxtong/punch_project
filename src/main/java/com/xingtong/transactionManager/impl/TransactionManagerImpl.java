package com.xingtong.transactionManager.impl;

import com.xingtong.config.DataBaseHikari;
import com.xingtong.exception.DataAccessException;
import com.xingtong.transactionManager.TransactionManager;

import java.sql.Connection;
import java.sql.SQLException;

public class TransactionManagerImpl implements TransactionManager {
    private static ThreadLocal<Connection> connectionThreadLocal = new ThreadLocal<>();

    public static Connection getConnectionThreadLocal() {
        return connectionThreadLocal.get();
    }

    @Override
    public void beginTransaction() {
        Connection connection;
        try {
            connection = DataBaseHikari.getConnection();
            connection.setAutoCommit(false);
        } catch (SQLException e) {
            throw new DataAccessException("获取连接失败", e);
        }
        connectionThreadLocal.set(connection);
    }

    @Override
    public void commitTransaction() {
        Connection connection = null;
        try {
            connection= connectionThreadLocal.get();
            if (connection == null) {
                return;
            }
            connection.commit();
            connection.setAutoCommit(true);
        } catch (SQLException e) {
            throw new DataAccessException("提交失败",e);
        } finally{
            try {
                connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            connectionThreadLocal.remove();
        }

    }

    @Override
    public void rollbackTransaction() {
        Connection connection=null;
        try {
            connection = connectionThreadLocal.get();
            if (connection == null) {
                return;
            }
            connection.rollback();
            connection.setAutoCommit(true);
        } catch (SQLException e) {
            throw new DataAccessException("回滚失败", e);
        } finally {
            try {
                connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            connectionThreadLocal.remove();
        }

    }
}
