package com.xingtong.model;

import java.time.LocalDate;

public class UserAndPunch {
    private Integer userId;         //user_id
    private String username;        //用户名
    private Boolean status;         //用户状态
    private Boolean task;           //是否完成每日任务
    private Boolean screenshot;     //是否提交截图
    private Boolean pull;           //是否提交题目
    private LocalDate createTime;   //创建时间
    private Boolean isLeave;        //是否请假

    @Override
    public String toString() {
        return "UserAndPunch{" +
                "userId=" + userId +
                ", userName='" + username + '\'' +
                ", status=" + status +
                ", task=" + task +
                ", screenshot=" + screenshot +
                ", pull=" + pull +
                ", createTime=" + createTime +
                ", isLeave=" + isLeave +
                '}';
    }

    public UserAndPunch(Integer userId, String username, Boolean status, Boolean task, Boolean screenshot, Boolean pull, LocalDate createTime, Boolean isLeave) {
        this.userId = userId;
        this.username = username;
        this.status = status;
        this.task = task;
        this.screenshot = screenshot;
        this.pull = pull;
        this.createTime = createTime;
        this.isLeave = isLeave;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return username;
    }

    public void setUserName(String userName) {
        this.username = userName;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public Boolean getTask() {
        return task;
    }

    public void setTask(Boolean task) {
        this.task = task;
    }

    public Boolean getScreenshot() {
        return screenshot;
    }

    public void setScreenshot(Boolean screenshot) {
        this.screenshot = screenshot;
    }

    public Boolean getPull() {
        return pull;
    }

    public void setPull(Boolean pull) {
        this.pull = pull;
    }

    public LocalDate getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDate createTime) {
        this.createTime = createTime;
    }

    public Boolean getLeave() {
        return isLeave;
    }

    public void setLeave(Boolean leave) {
        isLeave = leave;
    }
}
