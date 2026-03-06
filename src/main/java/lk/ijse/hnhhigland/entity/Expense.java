package lk.ijse.hnhhigland.entity;

import java.time.LocalDate;

public class Expense {
    private String expenseID;
    private String paymentID;
    private String expenseType;
    private double amount;
    private LocalDate expenseDate;
    private String description;
    private String userID;

    public Expense() {}

    public Expense(String expenseID, String paymentID, String expenseType, String description, String userID) {
        this.expenseID = expenseID;
        this.paymentID = paymentID;
        this.expenseType = expenseType;
        this.description = description;
        this.userID = userID;
    }

    public Expense(String expenseId, String paymentId, String expenseType, double amount, LocalDate expenseDate, String description, String userId) {
        this.expenseID = expenseId;
        this.paymentID = paymentId;
        this.expenseType = expenseType;
        this.amount = amount;
        this.expenseDate = expenseDate;
        this.description = description;
        this.userID = userId;
    }

    public String getExpenseID() {
        return expenseID;
    }

    public void setExpenseID(String expenseID) {
        this.expenseID = expenseID;
    }

    public String getPaymentID() {
        return paymentID;
    }

    public void setPaymentID(String paymentID) {
        this.paymentID = paymentID;
    }

    public String getExpenseType() {
        return expenseType;
    }

    public void setExpenseType(String expenseType) {
        this.expenseType = expenseType;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDate getExpenseDate() {
        return expenseDate;
    }

    public void setExpenseDate(LocalDate expenseDate) {
        this.expenseDate = expenseDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    @Override
    public String toString() {
        return "Expense{" +
                "expenseID='" + expenseID + '\'' +
                ", paymentID='" + paymentID + '\'' +
                ", expenseType='" + expenseType + '\'' +
                ", amount=" + amount +
                ", expenseDate=" + expenseDate +
                ", description='" + description + '\'' +
                ", userID='" + userID + '\'' +
                '}';
    }
}
