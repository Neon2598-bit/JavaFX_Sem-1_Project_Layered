package lk.ijse.hnhhigland.dao.custom.impl;

import lk.ijse.hnhhigland.dao.custom.BillDAO;
import lk.ijse.hnhhigland.entity.Bill;
import lk.ijse.hnhhigland.utill.CRUDUtill;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BillDAOImpl implements BillDAO {

    @Override
    public boolean save(Bill bill) throws SQLException {
        String sql = "INSERT INTO Bill (bill_id, bill_date, bill_customer_id, bill_user_id) VALUES (?,?,?,?)";

        return CRUDUtill.execute(
                sql,
                bill.getBillID(),
                bill.getBillDate(),
                bill.getCustomerID(),
                bill.getUserID()
        );
    }

    @Override
    public List<Bill> getAll() throws SQLException {
        return List.of();
    }

    @Override
    public Bill search(String id) throws SQLException {
        return null;
    }

    @Override
    public boolean update(Bill bill) throws SQLException {
        String sql = "UPDATE Bill SET bill_date = ?, bill_customer_id = ?, bill_user_id = ? WHERE bill_id = ?";

        return CRUDUtill.execute(
                sql,
                bill.getBillDate(),
                bill.getCustomerID(),
                bill.getUserID(),
                bill.getBillID()
        );
    }

    @Override
    public boolean delete(String billId) throws SQLException {
        String sql = "DELETE FROM Bill WHERE bill_id = ?";
        return CRUDUtill.execute(sql, billId);
    }

    @Override
    public String generateNextID() throws SQLException {
        String sql = "SELECT bill_id FROM Bill ORDER BY bill_id DESC LIMIT 1";
        ResultSet rs = CRUDUtill.execute(sql);

        if (rs.next()) {
            String lastId = rs.getString("bill_id");
            String prefix = lastId.replaceAll("[0-9]","");
            int number = Integer.parseInt (lastId.replaceAll("[^0-9]",""));
            number++;

            return prefix + String.format("%03d", number);
        } else {
            return "BILL001";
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
    public Bill search(String ID, String id) throws SQLException {
        return null;
    }

    @Override
    public boolean delete(String ID, String id) throws SQLException {
        return false;
    }

    @Override
    public List<String> getAllIDs() throws SQLException {
        String sql = "SELECT bill_id FROM Bill";
        ResultSet rs = CRUDUtill.execute(sql);

        List<String> list = new ArrayList<>();
        while (rs.next()) {
            list.add(rs.getString("bill_id"));
        }
        return list;
    }

    @Override
    public String getUserID (String billID) throws SQLException {
        String sql = "SELECT bill_user_id FROM Bill WHERE bill_id = ?";
        ResultSet rs = CRUDUtill.execute(sql, billID);

        if (rs.next()) {
            return rs.getString("bill_user_id");
        }
        return null;
    }
}
