package lk.ijse.hnhhigland.dto;

public class ProductDTO {
    private String itemID;
    private String itemName;
    private double itemUnitPrice;
    private double itemCostPrice;
    private String itemCategoryID;
    private int itemQuantity;
    private int reOrderLevel;

    public ProductDTO() {}

    public ProductDTO(String itemID, String itemName, double itemUnitPrice, double itemCostPrice, String itemCategoryID, int itemQuantity, int reOrderLevel) {
        this.itemID = itemID;
        this.itemName = itemName;
        this.itemUnitPrice = itemUnitPrice;
        this.itemCostPrice = itemCostPrice;
        this.itemCategoryID = itemCategoryID;
        this.itemQuantity = itemQuantity;
        this.reOrderLevel = reOrderLevel;
    }

    public ProductDTO(String productCategoryID, String productName, double productUnitPrice, double productCostPrice, int productQuantity, int productReOrderLevel) {
        this.itemCategoryID = productCategoryID;
        this.itemName = productName;
        this.itemUnitPrice = productUnitPrice;
        this.itemCostPrice = productCostPrice;
        this.itemQuantity = productQuantity;
        this.reOrderLevel = productReOrderLevel;
    }

    public String getItemID() {
        return itemID;
    }

    public String getItemName() {
        return itemName;
    }

    public double getItemUnitPrice() {
        return itemUnitPrice;
    }

    public double getItemCostPrice() {
        return itemCostPrice;
    }

    public String getItemCategoryID() {
        return itemCategoryID;
    }

    public int getItemQuantity() {
        return itemQuantity;
    }

    public int getReOrderLevel() {
        return reOrderLevel;
    }

    public void setItemID(String itemID) {
        this.itemID = itemID;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public void setItemUnitPrice(double itemUnitPrice) {
        this.itemUnitPrice = itemUnitPrice;
    }

    public void setItemCostPrice(double itemCostPrice) {
        this.itemCostPrice = itemCostPrice;
    }

    public void setItemCategoryID(String itemCategoryID) {
        this.itemCategoryID = itemCategoryID;
    }

    public void setItemQuantity(int itemQuantity) {
        this.itemQuantity = itemQuantity;
    }

    public void setReOrderLevel(int reOrderLevel) {
        this.reOrderLevel = reOrderLevel;
    }

    @Override
    public String toString() {
        return "{ " + itemID + ", " + itemName + ", " + itemUnitPrice + ", " + itemCostPrice +  ", " + itemCategoryID + ", " + itemQuantity + ", " + reOrderLevel + '}';
    }
}
