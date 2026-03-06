package lk.ijse.hnhhigland.bo.custom;

import lk.ijse.hnhhigland.dto.CustomerDTO;
import java.sql.SQLException;
import java.util.List;

public interface CustomerBO extends SuperBO {
    boolean saveCustomer (CustomerDTO customer) throws SQLException;
    List<CustomerDTO> getAllCustomer() throws SQLException;
    CustomerDTO searchCustomer(String id) throws SQLException;
    boolean updateCustomer(CustomerDTO customer) throws SQLException;
    boolean deleteCustomer (String id) throws SQLException;
    List<String> getAllCustomerIDs() throws SQLException;
    String generateNextCustomerID () throws SQLException;
}
