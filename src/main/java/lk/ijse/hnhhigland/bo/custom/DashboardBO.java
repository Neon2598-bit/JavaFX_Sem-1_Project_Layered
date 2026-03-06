package lk.ijse.hnhhigland.bo.custom;

import java.sql.SQLException;
import java.util.List;

public interface DashboardBO extends SuperBO{

    // Inventory
    List<String> getAllProductIDs() throws SQLException;

    //Customer
    List<String> getAllCustomerIDs() throws SQLException;

    //Supplier
    List<String> getAllSupplierIDs() throws SQLException;
}
