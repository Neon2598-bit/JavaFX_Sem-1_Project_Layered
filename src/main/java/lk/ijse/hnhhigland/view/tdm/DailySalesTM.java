package lk.ijse.hnhhigland.view.tdm;

public class DailySalesTM {

    private String billId;
    private String billTime;
    private String customerName;
    private int itemCount;
    private double totalAmount;
    private String paymentStatus;
    private String cashier;

    // Constructor
    public DailySalesTM(String billId, String billTime, String customerName,
                         int itemCount, double totalAmount, String paymentStatus,
                         String cashier) {
        this.billId = billId;
        this.billTime = billTime;
        this.customerName = customerName;
        this.itemCount = itemCount;
        this.totalAmount = totalAmount;
        this.paymentStatus = paymentStatus;
        this.cashier = cashier;
    }

    // Getters and Setters
    public String getBillId() {
        return billId;
    }

    public void setBillId(String billId) {
        this.billId = billId;
    }

    public String getBillTime() {
        return billTime;
    }

    public void setBillTime(String billTime) {
        this.billTime = billTime;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public int getItemCount() {
        return itemCount;
    }

    public void setItemCount(int itemCount) {
        this.itemCount = itemCount;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getCashier() {
        return cashier;
    }

    public void setCashier(String cashier) {
        this.cashier = cashier;
    }
}