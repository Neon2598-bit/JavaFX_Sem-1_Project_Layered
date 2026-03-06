package lk.ijse.hnhhigland.dto;

import java.time.LocalDate;

public class BillDTO {
    private String billID;
    private LocalDate billDate;
    private String customerID;
    private String userID;

    public BillDTO(String billID, LocalDate billDate, String customerID, String userID) {
        this.billID = billID;
        this.billDate = billDate;
        this.customerID = customerID;
        this.userID = userID;
    }

    public String getBillID() {
        return billID;
    }

    public LocalDate getBillDate() {
        return billDate;
    }

    public String getCustomerID() {
        return customerID;
    }

    public String getUserID() {
        return userID;
    }

    public void setBillID(String billID) {
        this.billID = billID;
    }

    public void setBillDate(LocalDate billDate) {
        this.billDate = billDate;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    @Override
    public String toString() {
        return "Bill{" + "billID=" + billID + ", billDate=" + billDate  + ", userID=" + userID + '}';
    }
}
