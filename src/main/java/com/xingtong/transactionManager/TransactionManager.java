package com.xingtong.transactionManager;

import java.sql.Connection;

public interface TransactionManager {

    //获取连接(关闭自动提交)
    void beginTransaction();

    //提交事务
    void commitTransaction();

    //回滚事务
    void rollbackTransaction();
}
