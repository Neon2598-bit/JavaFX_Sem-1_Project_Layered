package lk.ijse.hnhhigland.dao.custom.impl;

import lk.ijse.hnhhigland.dao.custom.PurchaseItemDAO;
import lk.ijse.hnhhigland.dto.PurchaseItemDTO;
import lk.ijse.hnhhigland.entity.Purchase_Item;
import lk.ijse.hnhhigland.utill.CRUDUtill;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PurchaseItemDAOImpl implements PurchaseItemDAO {

    public List<Purchase_Item> getAll() throws SQLException {
        String sql = "SELECT * FROM Purchase_Item";
        ResultSet rs = CRUDUtill.execute(sql);

        List<Purchase_Item> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new Purchase_Item(
                    rs.getString("purchase_id"),
                    rs.getString("item_id"),
                    rs.getInt("qty"),
                    rs.getDouble("unit_cost"),
                    rs.getDouble("sub_total")
            ));
        }
        return list;
    }

    @Override
    public Purchase_Item search(String id) throws SQLException {
        return null;
    }

    public Purchase_Item search(String purchaseID, String itemID) throws SQLException {
        String sql = "SELECT * FROM Purchase_Item WHERE purchase_id=? AND item_id=?";
        ResultSet rs = CRUDUtill.execute(sql, purchaseID, itemID);

        if (rs.next()) {
            return new Purchase_Item(
                    rs.getString("purchase_id"),
                    rs.getString("item_id"),
                    rs.getInt("qty"),
                    rs.getDouble("unit_cost"),
                    rs.getDouble("sub_total")
            );
        }
        return null;
    }

    public boolean save(Purchase_Item item) throws SQLException {
        String sql = "INSERT INTO Purchase_Item VALUES (?,?,?,?,?)";
        return CRUDUtill.execute(
                sql,
                item.getPurchaseID(),
                item.getItemID(),
                item.getItemQuantity(),
                item.getUnitPrice(),
                item.getSubTotal()
        );
    }

    public boolean update(Purchase_Item item) throws SQLException {
        String sql = "UPDATE Purchase_Item SET qty=?, unit_cost=?, sub_total=? WHERE purchase_id=? AND item_id=?";
        return CRUDUtill.execute(
                sql,
                item.getItemQuantity(),
                item.getUnitPrice(),
                item.getSubTotal(),
                item.getPurchaseID(),
                item.getItemID()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException {
        return false;
    }

    @Override
    public List<String> getAllIDs() throws SQLException {
        return List.of();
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

    public boolean delete(String purchaseID, String itemID) throws SQLException {
        String sql = "DELETE FROM Purchase_Item WHERE purchase_id=? AND item_id=?";
        return CRUDUtill.execute(sql, purchaseID, itemID);
    }

}
