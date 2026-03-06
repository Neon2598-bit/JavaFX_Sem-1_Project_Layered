package lk.ijse.hnhhigland.view.tdm;

public class ProductTM {
    private String itemID;
    private String categoryID;
    private String itemName;
    private int qty;
    private double unitPrice;
    private double costPrice;
    private String categoryName;
    private int reorderLevel;

    public ProductTM(String itemID, String categoryID, String itemName, int qty,
                       double unitPrice, double costPrice, String categoryName, int reorderLevel) {
        this.itemID = itemID;
        this.categoryID = categoryID;
        this.itemName = itemName;
        this.qty = qty;
        this.unitPrice = unitPrice;
        this.costPrice = costPrice;
        this.categoryName = categoryName;
        this.reorderLevel = reorderLevel;
    }

    public String getItemID() { return itemID; }
    public String getCategoryID() { return categoryID; }
    public String getItemName() { return itemName; }
    public int getQty() { return qty; }
    public double getUnitPrice() { return unitPrice; }
    public double getCostPrice() { return costPrice; }
    public String getCategoryName() { return categoryName; }
    public int getReorderLevel() { return reorderLevel; }
}
