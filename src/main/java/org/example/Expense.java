package org.example;

public class Expense {
    private int id;
    private String description;//描述
    private int amount;//金额
    private int month;//月份
    private String category;//类别
    public Expense() {}

    public Expense(String description,int amount,int month,String category) {
        this.amount = amount;
        this.description = description;
        this.month = month;
        this.category = category;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    public void setAmount(int amount) {
        this.amount = amount;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public void setMonth(int month) {
        this.month = month;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getId() {
        return id;
    }
    public String getDescription() {
        return description;
    }
    public int getAmount() {
        return amount;
    }
    public int getMonth() {
        return month;
    }
    public String getCategory() {
        return category;
    }
}
