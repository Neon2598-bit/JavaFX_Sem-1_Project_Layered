package lk.ijse.hnhhigland.entity;

public class Product {
    private String productID;
    private String productName;
    private double productUnitPrice;
    private double productCostPrice;
    private String productCategoryID;
    private int productQuantity;
    private int productReOrderLevel;

    public Product(String productID, String productName, double productUnitPrice, double productCostPrice, String productCategoryID, int productQuantity, int productReOrderLevel) {
        this.productID = productID;
        this.productName = productName;
        this.productUnitPrice = productUnitPrice;
        this.productCostPrice = productCostPrice;
        this.productCategoryID = productCategoryID;
        this.productQuantity = productQuantity;
        this.productReOrderLevel = productReOrderLevel;
    }

    public Product(String productName, double productUnitPrice, double productCostPrice, String productCategoryID, int productQuantity, int productReOrderLevel) {
        this.productName = productName;
        this.productUnitPrice = productUnitPrice;
        this.productCostPrice = productCostPrice;
        this.productCategoryID = productCategoryID;
        this.productQuantity = productQuantity;
        this.productReOrderLevel = productReOrderLevel;
    }

    public String getProductID() {
        return productID;
    }

    public void setProductID(String productID) {
        this.productID = productID;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getProductUnitPrice() {
        return productUnitPrice;
    }

    public void setProductUnitPrice(double productUnitPrice) {
        this.productUnitPrice = productUnitPrice;
    }

    public double getProductCostPrice() {
        return productCostPrice;
    }

    public void setProductCostPrice(double productCostPrice) {
        this.productCostPrice = productCostPrice;
    }

    public String getProductCategoryID() {
        return productCategoryID;
    }

    public void setProductCategoryID(String productCategoryID) {
        this.productCategoryID = productCategoryID;
    }

    public int getProductQuantity() {
        return productQuantity;
    }

    public void setProductQuantity(int productQuantity) {
        this.productQuantity = productQuantity;
    }

    public int getProductReOrderLevel() {
        return productReOrderLevel;
    }

    public void setProductReOrderLevel(int productReOrderLevel) {
        this.productReOrderLevel = productReOrderLevel;
    }

    @Override
    public String toString() {
        return "Product{" +
                "productID='" + productID + '\'' +
                ", productName='" + productName + '\'' +
                ", productUnitPrice=" + productUnitPrice +
                ", productCostPrice=" + productCostPrice +
                ", productCategoryID='" + productCategoryID + '\'' +
                ", productQuantity=" + productQuantity +
                ", productReOrderLevel=" + productReOrderLevel +
                '}';
    }
}
