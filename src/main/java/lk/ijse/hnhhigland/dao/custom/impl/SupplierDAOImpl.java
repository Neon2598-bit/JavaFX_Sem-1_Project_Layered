package lk.ijse.hnhhigland.dao.custom.impl;

import lk.ijse.hnhhigland.dao.custom.SupplierDAO;
import lk.ijse.hnhhigland.dto.SupplierDTO;
import lk.ijse.hnhhigland.entity.Supplier;
import lk.ijse.hnhhigland.utill.CRUDUtill;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SupplierDAOImpl implements SupplierDAO {

    @Override
    public boolean save(Supplier supplier) throws SQLException {
        String sql = "INSERT INTO Supplier VALUES (?,?,?,?)";
        return CRUDUtill.execute(sql,
                supplier.getSupplierID(),
                supplier.getSupplierName(),
                supplier.getSupplierAddress(),
                supplier.getSupplierContact());
    }

    @Override
    public List<Supplier> getAll() throws SQLException {
        String sql = "SELECT * FROM Supplier";

        ResultSet rs = CRUDUtill.execute(sql);
        List<Supplier> list = new ArrayList<>();

        while (rs.next()) {
            list.add(new Supplier(
                    rs.getString("supplier_id"),
                    rs.getString("supplier_name"),
                    rs.getString("supplier_address"),
                    rs.getString("supplier_phone")
            ));
        }

        return list;
    }

    @Override
    public Supplier search(String id) throws SQLException {
        String sql = "SELECT * FROM Supplier WHERE supplier_id=?";
        ResultSet rs = CRUDUtill.execute(sql, id);

        if (rs.next()) {
            return new Supplier(
                    rs.getString("supplier_id"),
                    rs.getString("supplier_name"),
                    rs.getString("supplier_address"),
                    rs.getString("supplier_phone")
            );
        }
        return null;
    }

    @Override
    public boolean update(Supplier supplier) throws SQLException {
        String sql = "UPDATE Supplier SET supplier_name=?, supplier_address=?, supplier_phone=? WHERE supplier_id=?";
        return CRUDUtill.execute(sql,
                supplier.getSupplierName(),
                supplier.getSupplierAddress(),
                supplier.getSupplierContact(),
                supplier.getSupplierID());
    }

    @Override
    public boolean delete(String id) throws SQLException {
        String sql = "DELETE FROM Supplier WHERE supplier_id=?";
        return CRUDUtill.execute(sql, id);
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
    public String generateNextID () throws SQLException {
        String sql = "SELECT supplier_id FROM Supplier ORDER BY supplier_id DESC LIMIT 1";
        ResultSet rs = CRUDUtill.execute(sql);

        if (rs.next()) {
            String lastID = rs.getString("supplier_id");

            String prefix = lastID.replaceAll("[0-9]","");
            int number = Integer.parseInt (lastID.replaceAll ("[^0-9]",""));
            number++;

            return prefix + String.format ("%03d", number);
        } else {
            return "SUP001";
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
    public Supplier search(String ID, String id) throws SQLException {
        return null;
    }

    @Override
    public boolean delete(String ID, String id) throws SQLException {
        return false;
    }
}
