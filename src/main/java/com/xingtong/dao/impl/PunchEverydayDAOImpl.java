package com.xingtong.dao.impl;

import com.xingtong.config.DataBaseHikari;
import com.xingtong.dao.PunchEverydayDAO;
import com.xingtong.exception.DataAccessException;
import com.xingtong.model.PunchEveryday;
import com.xingtong.transactionManager.impl.TransactionManagerImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PunchEverydayDAOImpl extends BaseDAO implements PunchEverydayDAO {

    @Override
    public PunchEveryday findByUserIdAndDate(Integer userId, LocalDate date) {
        if (userId == null || date == null) {
            return null;
        }
        Connection connection = DataBaseHikari.getConnection();
        try (PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM punch_everyday WHERE user_id=? AND create_time=?");) {
            preparedStatement.setInt(1, userId);
            preparedStatement.setObject(2, date);
            try (ResultSet resultSet = preparedStatement.executeQuery();) {
                PunchEveryday punchEveryday = null;
                if (resultSet.next()) {
                    punchEveryday = new PunchEveryday(userId);
                    punchEveryday.setId(resultSet.getInt("id"));
                    punchEveryday.setTask(resultSet.getBoolean("task"));
                    punchEveryday.setScreenshot(resultSet.getBoolean("screenshot"));
                    punchEveryday.setPull(resultSet.getBoolean("pull"));
                    punchEveryday.setCreateTime(resultSet.getDate("create_time").toLocalDate());
                    punchEveryday.setLeave(resultSet.getBoolean("is_leave"));
                }
                return punchEveryday;
            } catch (SQLException e) {
                throw new DataAccessException("结果获取失败", e);
            }
        } catch (SQLException e) {
            throw new DataAccessException("查询失败user_id为:" + userId, e);
        } finally {
            if (TransactionManagerImpl.getConnectionThreadLocal() == null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    @Override
    public List<PunchEveryday> findAllByDate(LocalDate date) {
        if (date == null) {
            return null;
        }
        List<PunchEveryday> punchEverydayList = new ArrayList<>();
        Connection connection = DataBaseHikari.getConnection();
        try (PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM punch_everyday WHERE create_time=?");) {
            preparedStatement.setObject(2, date);
            try (ResultSet resultSet = preparedStatement.executeQuery();) {
                PunchEveryday punchEveryday = null;
                while (resultSet.next()) {
                    punchEveryday = new PunchEveryday(resultSet.getInt("user_id"));
                    punchEveryday.setId(resultSet.getInt("id"));
                    punchEveryday.setTask(resultSet.getBoolean("task"));
                    punchEveryday.setScreenshot(resultSet.getBoolean("screenshot"));
                    punchEveryday.setPull(resultSet.getBoolean("pull"));
                    punchEveryday.setCreateTime(resultSet.getDate("create_time").toLocalDate());
                    punchEveryday.setLeave(resultSet.getBoolean("is_leave"));
                    punchEverydayList.add(punchEveryday);
                }
                return punchEverydayList;
            } catch (SQLException e) {
                throw new DataAccessException("结果获取失败", e);
            }
        } catch (SQLException e) {
            throw new DataAccessException("查询失败，查询时间：" + date, e);
        } finally {
            if (TransactionManagerImpl.getConnectionThreadLocal() == null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    @Override
    public Integer insert(PunchEveryday punchEveryday) {
        if (punchEveryday == null) {
            throw new DataAccessException("传入对象:punchEveryday为空");
        }
        return executeInsert("INSERT INTO punch_everyday(user_id,task,screenshot,pull,is_leave) VALUES(?,?,?,?,?)",
                punchEveryday.getUserId(),
                punchEveryday.getTask(),
                punchEveryday.getScreenshot(),
                punchEveryday.getPull(),
                punchEveryday.getLeave());
    }

    @Override
    public boolean updatePunch(PunchEveryday record) {
        if (record == null) {
            return false;
        }
        int i1 = executeUpdate("UPDATE punch_everyday SET task=?,screenshot=?,pull=?, is_leave=? WHERE id=?",
                record.getTask(),
                record.getScreenshot(),
                record.getPull(),
                record.getLeave(),
                record.getId());
        return i1 > 0;
    }

    @Override
    public boolean deleteByDate(LocalDate date) {
        if (date == null) {
            return false;
        }
        int i1 = executeUpdate("DELETE FROM punch_everyday WHERE create_time=?",
                date);
        return i1 > 0;
    }

}
