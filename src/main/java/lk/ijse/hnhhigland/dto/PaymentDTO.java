package lk.ijse.hnhhigland.dto;

import java.time.LocalDate;

public class PaymentDTO {
    private String paymentID;
    private String paymentType;  // Supplier Payment, Expenses, Loan Payment
    private double payAmount;
    private double paidAmount;
    private double pendingAmount;
    private LocalDate paymentDate;
    private String userID;
    private String billID;
    private String purchaseID;

    public PaymentDTO() {}

    public PaymentDTO(String paymentID, String paymentType, double payAmount, double paidAmount, double pendingAmount, LocalDate paymentDate, String userID, String billID, String purchaseID) {
        this.paymentID = paymentID;
        this.paymentType = paymentType;
        this.payAmount = payAmount;
        this.paidAmount = paidAmount;
        this.pendingAmount = pendingAmount;
        this.paymentDate = paymentDate;
        this.userID = userID;
        this.billID = billID;
        this.purchaseID = purchaseID;
    }

    public String getPaymentID() {
        return paymentID;
    }

    public void setPaymentID(String paymentID) {
        this.paymentID = paymentID;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public double getPayAmount() {
        return payAmount;
    }

    public void setPayAmount(double payAmount) {
        this.payAmount = payAmount;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(double paidAmount) {
        this.paidAmount = paidAmount;
    }

    public double getPendingAmount() {
        return pendingAmount;
    }

    public void setPendingAmount(double pendingAmount) {
        this.pendingAmount = pendingAmount;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getBillID() {
        return billID;
    }

    public void setBillID(String billID) {
        this.billID = billID;
    }

    public String getPurchaseID() {
        return purchaseID;
    }

    public void setPurchaseID(String purchaseID) {
        this.purchaseID = purchaseID;
    }

    @Override
    public String toString() {
        return "Payment{" +
                "paymentID='" + paymentID + '\'' +
                ", paymentType='" + paymentType + '\'' +
                ", payAmount=" + payAmount +
                ", paidAmount=" + paidAmount +
                ", pendingAmount=" + pendingAmount +
                ", paymentDate=" + paymentDate +
                ", userID='" + userID + '\'' +
                ", billID='" + billID + '\'' +
                ", purchaseID='" + purchaseID + '\'' +
                '}';
    }
}
