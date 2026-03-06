package lk.ijse.hnhhigland.dto;

public class SupplierDTO {
    private String supplierID;
    private String supplierName;
    private String supplierAddress;
    private String supplierPhone;

    public SupplierDTO() {}

    public SupplierDTO(String supplierID, String supplierName, String supplierAddress, String supplierPhone) {
        this.supplierID = supplierID;
        this.supplierName = supplierName;
        this.supplierAddress = supplierAddress;
        this.supplierPhone = supplierPhone;
    }

    public SupplierDTO (String supplierName, String supplierAddress, String supplierPhone) {
        this.supplierName = supplierName;
        this.supplierAddress = supplierAddress;
        this.supplierPhone = supplierPhone;
    }

    public String getSupplierID() {
        return supplierID;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public String getSupplierAddress() {
        return supplierAddress;
    }

    public String getSupplierPhone() {
        return supplierPhone;
    }

    public void setSupplierID(String supplierID) {
        this.supplierID = supplierID;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public void setSupplierAddress(String supplierAddress) {
        this.supplierAddress = supplierAddress;
    }

    public void setSupplierPhone(String supplierPhone) {
        this.supplierPhone = supplierPhone;
    }

    @Override
    public String toString() {
        return "{ " + supplierID + ", " + supplierName + ", " + supplierAddress + ", " + supplierPhone + " } ";
    }
}
