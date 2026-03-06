package lk.ijse.hnhhigland.dto;

public class SaleItemDTO {
    private String billID;
    private String itemID;
    private int itemQuantity;
    private double subTotal;
    private double costPrice;
    private double discount;
    private double totalAmount;

    public SaleItemDTO() {}

    public SaleItemDTO(String billID, String itemID, int itemQuantity, double subTotal, double costPrice, double discount, double totalAmount) {
        this.billID = billID;
        this.itemID = itemID;
        this.itemQuantity = itemQuantity;
        this.subTotal = subTotal;
        this.costPrice = costPrice;
        this.discount = discount;
        this.totalAmount = totalAmount;
    }

    public double getCostPrice() {return costPrice;}

    public void setCostPrice(double costPrice) {this.costPrice = costPrice;}

    public double getDiscount() {return discount;}

    public void setDiscount(double discount) {this.discount = discount;}

    public double getTotalAmount() {return totalAmount;}

    public String getBillID() {
        return billID;
    }

    public String getItemID() {
        return itemID;
    }

    public int getItemQuantity() {
        return itemQuantity;
    }

    public double getSubTotal() {
        return subTotal;
    }

    public void setBillID(String billID) {
        this.billID = billID;
    }

    public void setItemID(String itemID) {
        this.itemID = itemID;
    }

    public void setItemQuantity(int itemQuantity) {
        this.itemQuantity = itemQuantity;
    }

    public void setSubTotal(double subTotal) {
        this.subTotal = subTotal;
    }

    public void setTotalAmount(double totalAmount) {this.totalAmount = totalAmount;}

    @Override
    public String toString() {
        return "{ " + billID + ", " + itemID + ", " + itemQuantity + ", " + subTotal + ", " + totalAmount + " } ";
    }
}
