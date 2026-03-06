package lk.ijse.hnhhigland.bo.custom;

import lk.ijse.hnhhigland.dto.SupItemDTO;
import lk.ijse.hnhhigland.dto.SupplierDTO;

import java.sql.SQLException;
import java.util.List;

public interface SupplierBO extends SuperBO{

    //Supplier
    String generateNextSupplierID () throws SQLException;
    List<String> getAllSupplierIDs() throws SQLException;
    boolean deleteSupplier(String id) throws SQLException;
    boolean updateSupplier(SupplierDTO supplier) throws SQLException;
    SupplierDTO searchSupplier(String id) throws SQLException;
    List<SupplierDTO> getAllSupplier() throws SQLException;
    boolean saveSupplier(SupplierDTO supplier) throws SQLException;

    //SupplierItem
    boolean saveSupplierItem(SupItemDTO item) throws SQLException;
    List<SupItemDTO> getAllSupplierItem() throws SQLException;
    SupItemDTO searchSupplierItem(String supId, String itemId) throws SQLException;
    boolean updateSupplierItem(SupItemDTO item) throws SQLException;
    boolean deleteSupplierItem (String supID, String itemID) throws SQLException;
    List<String> getAllSupplierItemIDs() throws SQLException;

    //Inventory
    List<String> getAllProductIDs() throws SQLException;
}
