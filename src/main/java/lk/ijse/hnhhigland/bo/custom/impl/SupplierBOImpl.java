package lk.ijse.hnhhigland.bo.custom.impl;

import lk.ijse.hnhhigland.bo.custom.SupplierBO;
import lk.ijse.hnhhigland.dao.custom.DAOFactory;
import lk.ijse.hnhhigland.dao.custom.InventoryDAO;
import lk.ijse.hnhhigland.dao.custom.SupplierDAO;
import lk.ijse.hnhhigland.dao.custom.SupplierItemDAO;
import lk.ijse.hnhhigland.dto.SupItemDTO;
import lk.ijse.hnhhigland.dto.SupplierDTO;
import lk.ijse.hnhhigland.entity.Supplier;
import lk.ijse.hnhhigland.entity.SupplierItem;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SupplierBOImpl implements SupplierBO {

    private final SupplierDAO supplierDAO = (SupplierDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.SUPPLIER);
    private final SupplierItemDAO supplierItemDAO = (SupplierItemDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.SUPPLIER_ITEM);
    private final InventoryDAO inventoryDAO = (InventoryDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.INVENTORY);

    @Override
    public String generateNextSupplierID() throws SQLException {
        return supplierDAO.generateNextID();
    }

    @Override
    public List<String> getAllSupplierIDs() throws SQLException {
        return supplierDAO.getAllIDs();
    }

    @Override
    public boolean deleteSupplier(String id) throws SQLException {
        return supplierDAO.delete(id);
    }

    @Override
    public boolean updateSupplier(SupplierDTO supplier) throws SQLException {
        return supplierDAO.update(new Supplier(supplier.getSupplierID(), supplier.getSupplierName(), supplier.getSupplierAddress(), supplier.getSupplierPhone()));
    }

    @Override
    public SupplierDTO searchSupplier(String id) throws SQLException {
        Supplier supplier = supplierDAO.search(id);
        return new SupplierDTO(supplier.getSupplierName(), supplier.getSupplierAddress(), supplier.getSupplierContact());
    }

    @Override
    public List<SupplierDTO> getAllSupplier() throws SQLException {
        List<Supplier> supplierList =  supplierDAO.getAll();
        List<SupplierDTO> supplierDTOList = new ArrayList<>();
        for (Supplier supplier : supplierList) {
            supplierDTOList.add(new SupplierDTO(supplier.getSupplierID(), supplier.getSupplierName(), supplier.getSupplierAddress(), supplier.getSupplierContact()));
        }
        return supplierDTOList;
    }

    @Override
    public boolean saveSupplier(SupplierDTO supplier) throws SQLException {
        return supplierDAO.save(new Supplier(supplier.getSupplierID(), supplier.getSupplierName(), supplier.getSupplierAddress(), supplier.getSupplierPhone()));
    }

    @Override
    public boolean saveSupplierItem(SupItemDTO item) throws SQLException {
        return supplierItemDAO.save(new SupplierItem(item.getItemSupplierID(), item.getSupplierItemID(), item.getUnitPrice()));
    }

    @Override
    public List<SupItemDTO> getAllSupplierItem() throws SQLException {
        List<SupplierItem> supplierItemList =  supplierItemDAO.getAll();
        List<SupItemDTO> supItemDTOList = new ArrayList<>();
        for (SupplierItem supplierItem : supplierItemList) {
            supItemDTOList.add(new SupItemDTO(supplierItem.getSupplierID(), supplierItem.getSupplierItemID(), supplierItem.getItemUnitPrice()));
        }
        return supItemDTOList;
    }

    @Override
    public SupItemDTO searchSupplierItem(String supId, String itemId) throws SQLException {
        SupplierItem supplierItem =  supplierItemDAO.search(supId,itemId);
        return new SupItemDTO(supplierItem.getSupplierID(), supplierItem.getSupplierItemID(), supplierItem.getItemUnitPrice());
    }

    @Override
    public boolean updateSupplierItem(SupItemDTO item) throws SQLException {
        return supplierItemDAO.update(new SupplierItem(item.getItemSupplierID(), item.getItemSupplierID(), item.getUnitPrice()));
    }

    @Override
    public boolean deleteSupplierItem(String supID, String itemID) throws SQLException {
        return supplierItemDAO.delete(supID,itemID);
    }

    @Override
    public List<String> getAllSupplierItemIDs() throws SQLException {
        return supplierItemDAO.getAllIDs();
    }

    @Override
    public List<String> getAllProductIDs() throws SQLException {
        return inventoryDAO.getAllIDs();
    }
}
