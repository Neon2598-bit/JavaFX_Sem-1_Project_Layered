package lk.ijse.hnhhigland.bo.custom;

import javafx.collections.ObservableList;
import lk.ijse.hnhhigland.dto.BillDTO;
import lk.ijse.hnhhigland.dto.ProductDTO;
import lk.ijse.hnhhigland.dto.SaleItemDTO;
import lk.ijse.hnhhigland.view.tdm.BillItemTM;
import net.sf.jasperreports.engine.*;
import java.sql.SQLException;
import java.util.List;

public interface PlaceOrderBO extends SuperBO{
    //Bill
    boolean saveBill(BillDTO bill) throws SQLException;
    boolean updateBill(BillDTO bill) throws SQLException;
    boolean deleteBill(String billId) throws SQLException;
    String generateNextBillID() throws SQLException;
    List<String> getAllBillIDs() throws SQLException;

    //User
    List<String> getAllUserIDs() throws SQLException;

    //Customer
    List<String> getAllCustomerIDs() throws SQLException;

    //Sale_Item
    boolean searchSaleItem (String billId) throws SQLException;
    boolean saveSaleItem(SaleItemDTO saleItem) throws SQLException;
    void printBillPDF (String billId) throws SQLException, JRException;

    //Inventory
    List<String> getAllProductNames() throws SQLException;
    ProductDTO searchProductByName(String itemName) throws SQLException;
    boolean updateProductStock(String itemId, int quantity) throws SQLException;
    ProductDTO searchProduct(String ID) throws SQLException;

    //Transaction
    double calculateGrandTotal(ObservableList<BillItemTM> billItems);
    void saveReceipt(String billID, ObservableList<BillItemTM> billItems);
}
