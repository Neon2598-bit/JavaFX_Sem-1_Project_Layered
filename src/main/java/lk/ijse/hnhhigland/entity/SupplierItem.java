package lk.ijse.hnhhigland.entity;

public class SupplierItem {
    private String supplierID;
    private String supplierItemID;
    private double itemUnitPrice;

    public SupplierItem() {}

    public SupplierItem(String supplierID, String supplierItemID, double itemUnitPrice) {
        this.supplierID = supplierID;
        this.supplierItemID = supplierItemID;
        this.itemUnitPrice = itemUnitPrice;
    }

    public String getSupplierID() {
        return supplierID;
    }

    public void setSupplierID(String supplierID) {
        this.supplierID = supplierID;
    }

    public String getSupplierItemID() {
        return supplierItemID;
    }

    public void setSupplierItemID(String supplierItemID) {
        this.supplierItemID = supplierItemID;
    }

    public double getItemUnitPrice() {
        return itemUnitPrice;
    }

    public void setItemUnitPrice(double itemUnitPrice) {
        this.itemUnitPrice = itemUnitPrice;
    }

    @Override
    public String toString() {
        return "SupplierItem{" +
                "supplierID='" + supplierID + '\'' +
                ", supplierItemID='" + supplierItemID + '\'' +
                ", itemUnitPrice=" + itemUnitPrice +
                '}';
    }
}
