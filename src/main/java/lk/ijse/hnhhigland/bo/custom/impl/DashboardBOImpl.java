package lk.ijse.hnhhigland.bo.custom.impl;

import lk.ijse.hnhhigland.bo.custom.DashboardBO;
import lk.ijse.hnhhigland.dao.custom.*;

import java.sql.SQLException;
import java.util.List;

public class DashboardBOImpl implements DashboardBO {

    private final InventoryDAO inventoryDAO = (InventoryDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.INVENTORY);
    private final CustomerDAO customerDAO = (CustomerDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.CUSTOMER);
    private final SupplierDAO supplierDAO = (SupplierDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.SUPPLIER);

    @Override
    public List<String> getAllProductIDs() throws SQLException {
        return inventoryDAO.getAllIDs();
    }

    @Override
    public List<String> getAllCustomerIDs() throws SQLException {
        List<String> stringList = customerDAO.getAllIDs();
        return stringList;
    }

    @Override
    public List<String> getAllSupplierIDs() throws SQLException {
        return supplierDAO.getAllIDs();
    }
}
