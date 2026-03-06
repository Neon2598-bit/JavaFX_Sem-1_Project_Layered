package lk.ijse.hnhhigland.dto;

public class SupItemDTO {
    private String itemSupplierID;
    private String supplierItemID;
    private double unitPrice;

    public SupItemDTO(String itemSupplierID, String supplierItemID, double unitPrice) {
        this.itemSupplierID = itemSupplierID;
        this.supplierItemID = supplierItemID;
        this.unitPrice = unitPrice;
    }

    public String getItemSupplierID() {
        return itemSupplierID;
    }

    public String getSupplierItemID() {
        return supplierItemID;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setItemSupplierID(String itemSupplierID) {
        this.itemSupplierID = itemSupplierID;
    }

    public void setSupplierItemID(String supplierItemID) {
        this.supplierItemID = supplierItemID;
    }

    public void setUnitPrice(double supplierPrice) {
        this.unitPrice = unitPrice;
    }

    @Override
    public String toString() {
        return "{ " +  itemSupplierID + ", " + supplierItemID + ", " + unitPrice + " }";
    }
}
