package com.xingtong.model;

public class User {
    private Integer id;
    private String userName;        //用户名
    private Boolean status;     //用户状态

    //无参构造
    public User(){
        this.id=null;
        this.userName=null;
        this.status=null;
    }

    //有参构造
    public User(Integer id, String userName, Boolean status) {
        this.id = id;
        this.userName = userName;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", userName='" + userName + '\'' +
                ", status=" + status +
                '}';
    }
}
