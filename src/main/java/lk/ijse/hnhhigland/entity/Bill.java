package lk.ijse.hnhhigland.entity;

import java.time.LocalDate;

public class Bill {
    private String billID;
    private LocalDate billDate;
    private String customerID;
    private String userID;

    public Bill() {}

    public Bill(String billID, LocalDate billDate, String customerID, String userID) {
        this.billID = billID;
        this.billDate = billDate;
        this.customerID = customerID;
        this.userID = userID;
    }

    public String getBillID() {
        return billID;
    }

    public void setBillID(String billID) {
        this.billID = billID;
    }

    public LocalDate getBillDate() {
        return billDate;
    }

    public void setBillDate(LocalDate billDate) {
        this.billDate = billDate;
    }

    public String getCustomerID() {
        return customerID;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    @Override
    public String toString() {
        return "Bill{" +
                "billID='" + billID + '\'' +
                ", billDate=" + billDate +
                ", customerID='" + customerID + '\'' +
                ", userID='" + userID + '\'' +
                '}';
    }
}
