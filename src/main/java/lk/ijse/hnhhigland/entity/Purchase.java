package lk.ijse.hnhhigland.entity;

import java.time.LocalDate;

public class Purchase {
    private String purchaseID;
    private String supplierID;
    private LocalDate purchaseDate;
    private String userID;

    public Purchase() {}

    public Purchase(String purchaseID, String supplierID, LocalDate purchaseDate, String userID) {
        this.purchaseID = purchaseID;
        this.supplierID = supplierID;
        this.purchaseDate = purchaseDate;
        this.userID = userID;
    }

    public String getPurchaseID() {
        return purchaseID;
    }

    public void setPurchaseID(String purchaseID) {
        this.purchaseID = purchaseID;
    }

    public String getSupplierID() {
        return supplierID;
    }

    public void setSupplierID(String supplierID) {
        this.supplierID = supplierID;
    }

    public LocalDate getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(LocalDate purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    @Override
    public String toString() {
        return "Purchase{" +
                "purchaseID='" + purchaseID + '\'' +
                ", supplierID='" + supplierID + '\'' +
                ", purchaseDate=" + purchaseDate +
                ", userID='" + userID + '\'' +
                '}';
    }
}
