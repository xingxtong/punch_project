package com.xingtong.dao;

import java.util.List;

public interface BaseDao {

    //修改Base
    void update(String sql,Object...parameters);

    //查询Base
    <T> List<T> selectAll(String sql, Object...parameters);
    void selectOne(String sql,Object...parameters);

}
