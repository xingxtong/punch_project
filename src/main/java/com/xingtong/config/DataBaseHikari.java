package com.xingtong.config;

import com.xingtong.exception.DataAccessException;
import com.xingtong.transactionManager.impl.TransactionManagerImpl;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

public class DataBaseHikari {
    private static DataSource dataSource;

    static {
        Properties properties = new Properties();
        InputStream resourceAsStream = DataBaseHikari.class.getClassLoader().getResourceAsStream("db.properties");
        try {
            properties.load(resourceAsStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        HikariConfig hikariConfig = new HikariConfig(properties);
        dataSource = new HikariDataSource(hikariConfig);
    }

    public static Connection getConnection(){
        Connection connection = TransactionManagerImpl.getConnectionThreadLocal();
        if (connection == null) {
            try {
                connection= dataSource.getConnection();
            } catch (SQLException e) {
                throw new DataAccessException("获取连接失败",e);
            }
        }
        return connection;
    }
}
