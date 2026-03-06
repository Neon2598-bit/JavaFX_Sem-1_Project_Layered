package lk.ijse.hnhhigland.dao.custom.impl;

import lk.ijse.hnhhigland.dao.custom.SupplierItemDAO;
import lk.ijse.hnhhigland.dto.SupItemDTO;
import lk.ijse.hnhhigland.entity.SupplierItem;
import lk.ijse.hnhhigland.utill.CRUDUtill;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SupplierItemDAOImpl implements SupplierItemDAO {

    @Override
    public boolean save(SupplierItem item) throws SQLException {
        String sql = "INSERT INTO Sup_Item VALUES (?,?,?)";
        return CRUDUtill.execute(sql,
                item.getSupplierID(),
                item.getSupplierItemID(),
                item.getItemUnitPrice());
    }

    @Override
    public List<SupplierItem> getAll() throws SQLException {
        String sql = "SELECT * FROM Sup_Item";
        ResultSet rs = CRUDUtill.execute(sql);

        List<SupplierItem> list = new ArrayList<>();

        while (rs.next()) {
            list.add(new SupplierItem(
                    rs.getString("item_supplier_id"),
                    rs.getString("sup_item_id"),
                    rs.getDouble("unit_Price")
            ));
        }
        return list;
    }

    @Override
    public SupplierItem search(String id) throws SQLException {
        return null;
    }

    @Override
    public SupplierItem search(String supId, String itemId) throws SQLException {
        String sql = "SELECT * FROM Sup_Item WHERE item_supplier_id=? AND sup_item_id=?";
        ResultSet rs = CRUDUtill.execute(sql, supId, itemId);

        if (rs.next()) {
            return new SupplierItem(
                    rs.getString("item_supplier_id"),
                    rs.getString("sup_item_id"),
                    rs.getDouble("unit_Price")
            );
        }
        return null;
    }

    @Override
    public boolean update(SupplierItem item) throws SQLException {
        String sql = "UPDATE Sup_Item SET unit_Price=? WHERE item_supplier_id=? AND sup_item_id=?";
        return CRUDUtill.execute(sql,
                item.getItemUnitPrice(),
                item.getSupplierID(),
                item.getSupplierItemID());
    }

    @Override
    public boolean delete(String id) throws SQLException {
        return false;
    }

    @Override
    public boolean delete (String supID, String itemID) throws SQLException {
        String sql = "DELETE FROM Sup_Item WHERE item_supplier_id=? AND sup_item_id=?";
        return CRUDUtill.execute(sql, supID, itemID);
    }

    @Override
    public List<String> getAllIDs() throws SQLException {
        String sql = "SELECT supplier_id FROM Supplier";

        ResultSet rs = CRUDUtill.execute(sql);

        List<String> list = new ArrayList<>();
        while (rs.next()) {
            list.add(rs.getString("supplier_id"));
        }
        return list;
    }

    @Override
    public String generateNextID() throws SQLException {
        return "";
    }

    @Override
    public boolean isExist(String ID) throws SQLException {
        return false;
    }

    @Override
    public boolean isInUse(String ID) throws SQLException {
        return false;
    }
}
