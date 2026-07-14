package com.xingtong;

import com.xingtong.config.DataBaseHikari;
import com.xingtong.model.UserAndPunch;
import com.xingtong.service.PunchService;
import com.xingtong.service.UserService;
import com.xingtong.service.impl.PunchServiceImpl;
import com.xingtong.service.impl.UserServiceImpl;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;


public class main {

    //声明服务对象
    static PunchService punchService = new PunchServiceImpl();
    static UserService userService = new UserServiceImpl();

    //分配一个线程给计时
    static final ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(1);


    //初始化内容没问题

    public static void main(String[] args) throws SQLException {
        List<UserAndPunch> uap = userService.findUAP(true, LocalDate.now());
        int k = uap.size();
        for (int i = 0; i < k; i++) {
            System.out.println(uap.get(i));
        }
    }

    //启动定时功能
    private static void scheduledStart() {
        scheduledNextTask();
    }

    //定时功能
    private static void scheduledNextTask() {
        //使用一个毫秒作为单位
        LocalDateTime now = LocalDateTime.now();
        //获取第二天的初始时间
        LocalDateTime next = LocalDateTime.now().toLocalDate().plusDays(1).atStartOfDay();
        long du = Duration.between(now, next).toMillis();
        scheduledExecutorService.schedule(() -> {
            try {
                int k = 0;
                //初始化每天的打卡情况(超过5次就不试了)
                while (!punchService.initializeTodayPunch()) {
                    if (++k == 5) break;
                    try {
                        TimeUnit.SECONDS.sleep(5);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                k = 0;
                //删掉旧打卡
                while (!punchService.deleteOldRecode()) {
                    if (++k == 5) break;
                    try {
                        TimeUnit.SECONDS.sleep(5);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            } catch (Exception e) {
                System.out.println("任务出错");
            } finally {
                scheduledNextTask();
            }
        }, du, TimeUnit.MILLISECONDS);
    }

    //关闭定时
    private static void scheduledStop() {
        scheduledExecutorService.shutdown();
        try {
            if (!scheduledExecutorService.awaitTermination(5, TimeUnit.SECONDS)) {
                scheduledExecutorService.shutdownNow();
            }
        } catch (InterruptedException e) {
            scheduledExecutorService.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
