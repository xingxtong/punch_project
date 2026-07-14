package com.xingtong.model;

import java.time.LocalDate;

public class PunchEveryday {
    private Integer id;
    private Integer userId;         //打卡人员的在User表中的id
    private Boolean task;           //是否完成每日任务
    private Boolean screenshot;     //是否提交截图
    private Boolean pull;           //是否提交题目
    private LocalDate createTime;   //创建时间
    private Boolean isLeave;        //是否请假

    public Boolean getLeave() {
        return isLeave;
    }

    public void setLeave(Boolean leave) {
        isLeave = leave;
    }

    public LocalDate getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDate createTime) {
        this.createTime = createTime;
    }

    //直接创建每个用户对应的实例
    public PunchEveryday(Integer userId){
        this.userId=userId;
        this.task=false;
        this.screenshot=false;
        this.pull=false;
        this.createTime=LocalDate.now();
        this.isLeave=false;
    }

    //按照参数生成实例
    public PunchEveryday( Integer userId, Boolean task, Boolean screenshot, Boolean pull, LocalDate createTime, Boolean isLeave) {
        this.userId = userId;
        this.task = task;
        this.screenshot = screenshot;
        this.pull = pull;
        this.createTime = createTime;
        this.isLeave = isLeave;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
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

    @Override
    public String toString() {
        return "PunchEveryday{" +
                "id=" + id +
                ", userId=" + userId +
                ", task=" + task +
                ", screenshot=" + screenshot +
                ", pull=" + pull +
                ", createTime=" + createTime +
                ", isLeave=" + isLeave +
                '}';
    }
}
