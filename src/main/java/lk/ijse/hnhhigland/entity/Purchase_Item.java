package lk.ijse.hnhhigland.entity;

public class Purchase_Item {
    private String purchaseID;
    private String itemID;
    private int itemQuantity;
    private double unitPrice;
    private double subTotal;

    public Purchase_Item() {}

    public Purchase_Item(String purchaseID, String itemID, int itemQuantity, double unitPrice, double subTotal) {
        this.purchaseID = purchaseID;
        this.itemID = itemID;
        this.itemQuantity = itemQuantity;
        this.unitPrice = unitPrice;
        this.subTotal = subTotal;
    }

    public String getPurchaseID() {
        return purchaseID;
    }

    public void setPurchaseID(String purchaseID) {
        this.purchaseID = purchaseID;
    }

    public String getItemID() {
        return itemID;
    }

    public void setItemID(String itemID) {
        this.itemID = itemID;
    }

    public int getItemQuantity() {
        return itemQuantity;
    }

    public void setItemQuantity(int itemQuantity) {
        this.itemQuantity = itemQuantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public double getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(double subTotal) {
        this.subTotal = subTotal;
    }

    @Override
    public String toString() {
        return "Purchase_Item{" +
                "purchaseID='" + purchaseID + '\'' +
                ", itemID='" + itemID + '\'' +
                ", itemQuantity=" + itemQuantity +
                ", unitPrice=" + unitPrice +
                ", subTotal=" + subTotal +
                '}';
    }
}
