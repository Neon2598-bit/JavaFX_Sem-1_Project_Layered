package lk.ijse.hnhhigland.dto;

import java.time.LocalDate;

public class PurchaseDTO {
    private String purchaseID;
    private String supplierID;
    private LocalDate purchaseDate;
    private String userID;

    public PurchaseDTO(){}

    public PurchaseDTO(String purchaseID, String supplierID, LocalDate purchaseDate, String userID) {
        this.purchaseID = purchaseID;
        this.supplierID = supplierID;
        this.purchaseDate = purchaseDate;
        this.userID = userID;
    }

    public String getPurchaseID() {
        return purchaseID;
    }

    public String getSupplierID() {
        return supplierID;
    }

    public LocalDate getPurchaseDate() {
        return purchaseDate;
    }

    public String getUserID() {
        return userID;
    }

    public void setPurchaseID(String purchaseID) {
        this.purchaseID = purchaseID;
    }

    public void setSupplierID(String supplierID) {
        this.supplierID = supplierID;
    }

    public void setPurchaseDate(LocalDate purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    @Override
    public String toString() {
        return "{ " + purchaseID + ", " + supplierID + ", " + purchaseDate + ", " + userID + " }";
    }
}
