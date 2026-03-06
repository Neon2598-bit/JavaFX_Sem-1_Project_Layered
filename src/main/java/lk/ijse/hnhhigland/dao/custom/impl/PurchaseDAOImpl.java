package lk.ijse.hnhhigland.dao.custom.impl;

import lk.ijse.hnhhigland.dao.custom.PurchaseDAO;
import lk.ijse.hnhhigland.dto.PurchaseDTO;
import lk.ijse.hnhhigland.entity.Purchase;
import lk.ijse.hnhhigland.utill.CRUDUtill;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PurchaseDAOImpl implements PurchaseDAO {

    @Override
    public boolean save(Purchase purchase) throws SQLException {
        String sql = "INSERT INTO Purchase VALUES (?,?,?,?)";
        return CRUDUtill.execute(
                sql,
                purchase.getPurchaseID(),
                purchase.getSupplierID(),
                purchase.getPurchaseDate(),
                purchase.getUserID()
        );
    }

    @Override
    public List<Purchase> getAll() throws SQLException {
        String sql = "SELECT * FROM Purchase";
        ResultSet rs = CRUDUtill.execute(sql);

        List<Purchase> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new Purchase(
                    rs.getString("purchase_id"),
                    rs.getString("supplier_id"),
                    rs.getDate("purchase_date").toLocalDate(),
                    rs.getString("user_id")
            ));
        }
        return list;
    }

    @Override
    public Purchase search(String id) throws SQLException {
        String sql = "SELECT * FROM Purchase WHERE purchase_id = ?";
        ResultSet rs = CRUDUtill.execute(sql, id);

        if (rs.next()) {
            return new Purchase(
                    rs.getString("purchase_id"),
                    rs.getString("supplier_id"),
                    rs.getDate("purchase_date").toLocalDate(),
                    rs.getString("user_id")
            );
        }
        return null;
    }

    @Override
    public boolean update(Purchase purchase) throws SQLException {
        String sql = "UPDATE Purchase SET supplier_id=?, purchase_date=?, user_id=? WHERE purchase_id=?";
        return CRUDUtill.execute(
                sql,
                purchase.getSupplierID(),
                purchase.getPurchaseDate(),
                purchase.getUserID(),
                purchase.getPurchaseID()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException {
        String sql = "DELETE FROM Purchase WHERE purchase_id=?";
        return CRUDUtill.execute(sql, id);
    }

    @Override
    public List<String> getAllIDs() throws SQLException {
        String sql = "SELECT purchase_id FROM Purchase";
        ResultSet rs = CRUDUtill.execute(sql);

        List<String> list = new ArrayList<>();

        while (rs.next()) {
            list.add(rs.getString("purchase_id"));
        }
        return list;
    }

    @Override
    public String generateNextID () throws SQLException {
        String sql = "SELECT purchase_id FROM Purchase ORDER BY purchase_id DESC LIMIT 1";
        ResultSet resultSet = CRUDUtill.execute(sql);

        if (resultSet.next()) {
            String lastID = resultSet.getString("purchase_id");

            String prefix = lastID.replaceAll ("[0-9]","");
            int number = Integer.parseInt (lastID.replaceAll ("[^0-9]",""));
            number++;

            return prefix + String.format("%03d", number);
        }else{
            return "PUR001";
        }
    }

    @Override
    public boolean isExist(String ID) throws SQLException {
        return false;
    }

    @Override
    public boolean isInUse(String ID) throws SQLException {
        return false;
    }

    @Override
    public Purchase search(String ID, String id) throws SQLException {
        return null;
    }

    @Override
    public boolean delete(String ID, String id) throws SQLException {
        return false;
    }
}
