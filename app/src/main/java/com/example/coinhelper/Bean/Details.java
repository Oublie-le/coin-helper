package com.example.coinhelper.Bean;

public class Details {
    private String username;
    private String date;
    private String operation;
    private double money;
    private int icon;
    private String other;

    // 构造函数
    public Details(String username, String date, String operation, double money, int icon,String other) {
        this.username = username;
        this.date = date;
        this.operation = operation;
        this.money = money;
        this.icon = icon;
        this.other = other;
    }
    public Details(){

    }
    // toString() 方法
    @Override
    public String toString() {
        return "Details{" +
                "username='" + username + '\'' +
                ", date='" + date + '\'' +
                ", operation='" + operation + '\'' +
                ", money=" + money +
                ", icon=" + icon +
                ", other=" + other+
                '}';
    }

    // get 和 set 方法
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public double getMoney() {
        return money;
    }

    public void setMoney(double money) {
        this.money = money;
    }

    public int getIcon() {
        return icon;
    }

    public void setIcon(int icon) {
        this.icon = icon;
    }

    public String getOther() {
        return other;
    }

    public void setOther(String other) {
        this.other = other;
    }
}

