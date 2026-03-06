package lk.ijse.hnhhigland.bo.custom;

import lk.ijse.hnhhigland.dto.ProductDTO;
import lk.ijse.hnhhigland.dto.PurchaseDTO;
import lk.ijse.hnhhigland.dto.PurchaseItemDTO;
import java.sql.SQLException;
import java.util.List;

public interface PurchasesBO extends SuperBO{

    // Purchase
    boolean savePurchases(PurchaseDTO purchase) throws SQLException;
    List<PurchaseDTO> getAllPurchases() throws SQLException;
    PurchaseDTO searchPurchases(String id) throws SQLException;
    boolean updatePurchases(PurchaseDTO purchase) throws SQLException;
    boolean deletePurchases(String id) throws SQLException;
    List<String> getAllPurchaseIDs() throws SQLException;
    String generateNextPurchaseID () throws SQLException;

    //PurchaseItem
    List<PurchaseItemDTO> getAllPurchaseItems() throws SQLException;
    PurchaseItemDTO searchPurchaseItem(String purchaseID, String itemID) throws SQLException;
    boolean savePurchaseItem(PurchaseItemDTO item) throws SQLException;
    boolean updatePurchaseItem(PurchaseItemDTO item) throws SQLException;
    boolean deletePurchaseItem(String purchaseID, String itemID) throws SQLException;

    //Transaction
    void savePurchaseItems(String purchaseID, String itemID, int qty, double unitPrice, double subTotal) throws SQLException;
    void updatePurchaseItem (String purchaseID, String itemID, int newQty, double unitCost) throws SQLException;
    void deleteItemPurchase (String purchaseID, String itemID);

    //Inventory
    ProductDTO searchProduct(String ID) throws SQLException;
    List<String> getAllProductIDs() throws SQLException;

    //User
    List<String> getAllUserIDs() throws SQLException;
    String generateNextUserID () throws SQLException;

    //Supplier
    List<String> getAllSupplierIDs() throws SQLException;
    String generateNextSupplierID () throws SQLException;
}
