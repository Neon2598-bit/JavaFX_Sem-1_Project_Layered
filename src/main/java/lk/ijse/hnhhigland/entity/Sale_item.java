package lk.ijse.hnhhigland.entity;

public class Sale_item {
    private String billID;
    private String itemID;
    private int itemQuantity;
    private double subTotal;
    private double costPrice;
    private double discount;
    private double totalAmount;

    public Sale_item() {}

    public Sale_item(String billID, String itemID, int itemQuantity, double subTotal, double costPrice, double discount, double totalAmount) {
        this.billID = billID;
        this.itemID = itemID;
        this.itemQuantity = itemQuantity;
        this.subTotal = subTotal;
        this.costPrice = costPrice;
        this.discount = discount;
        this.totalAmount = totalAmount;
    }

    public String getBillID() {
        return billID;
    }

    public void setBillID(String billID) {
        this.billID = billID;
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

    public double getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(double subTotal) {
        this.subTotal = subTotal;
    }

    public double getCostPrice() {
        return costPrice;
    }

    public void setCostPrice(double costPrice) {
        this.costPrice = costPrice;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    @Override
    public String toString() {
        return "Sale_item{" +
                "billID='" + billID + '\'' +
                ", itemID='" + itemID + '\'' +
                ", itemQuantity=" + itemQuantity +
                ", subTotal=" + subTotal +
                ", costPrice=" + costPrice +
                ", discount=" + discount +
                ", totalAmount=" + totalAmount +
                '}';
    }
}
