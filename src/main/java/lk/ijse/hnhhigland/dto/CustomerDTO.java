package lk.ijse.hnhhigland.dto;

public class CustomerDTO {
    private String customerID;
    private String customerName;
    private String customerAddress;
    private String customerPhone;
    private String customerDescription;

    public CustomerDTO() {}

    public CustomerDTO(String customerID, String customerName, String customerAddress, String customerPhone, String customerDescription) {
        this.customerID = customerID;
        this.customerName = customerName;
        this.customerAddress = customerAddress;
        this.customerPhone = customerPhone;
        this.customerDescription = customerDescription;
    }

    public String getCustomerID() {
        return customerID;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerAddress() {
        return customerAddress;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public String getCustomerDescription() {
        return customerDescription;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setCustomerAddress(String customerAddress) {
        this.customerAddress = customerAddress;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public void setCustomerDescription(String customerDescription) {
        this.customerDescription = customerDescription;
    }

    @Override
    public String toString() {
        return "[ " + customerName + ", " + customerAddress + ", " + customerPhone + ", " + customerDescription + " ]";
    }
}
