package lk.ijse.hnhhigland.dao.custom.impl;

import lk.ijse.hnhhigland.dao.custom.PaymentDAO;
import lk.ijse.hnhhigland.entity.Payment;
import lk.ijse.hnhhigland.utill.CRUDUtill;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAOImpl implements PaymentDAO {

    @Override
    public boolean save(Payment payment) throws SQLException {
        String sql = "INSERT INTO Payment VALUES (?,?,?,?,?,?,?,?,?)";

        return CRUDUtill.execute(sql,
                payment.getPaymentID(),
                payment.getPaymentType(),
                payment.getTotalPayment(),
                payment.getPaidAmount(),
                payment.getPendingAmount(),
                payment.getPaymentDate(),
                payment.getUserID(),
                payment.getBillID(),
                payment.getPurchaseID()
        );
    }

    @Override
    public Payment search(String id) throws SQLException {
        String sql = "SELECT * FROM Payment WHERE payment_id=?";
        ResultSet rs = CRUDUtill.execute(sql, id);

        if (rs.next()) {
            return new Payment(
                    rs.getString("payment_id"),
                    rs.getString("payment_type"),
                    rs.getDouble("total_payment"),
                    rs.getDouble("paid_amount"),
                    rs.getDouble("pending_amount"),
                    rs.getDate("payment_date").toLocalDate(),
                    rs.getString("user_id"),
                    rs.getString("bill_id"),
                    rs.getString("purchase_id")
            );
        }
        return null;
    }

    @Override
    public boolean update(Payment payment) throws SQLException {
        String sql = "UPDATE Payment SET payment_type=?, total_payment=?, paid_amount=?, pending_amount=?, payment_date=?, user_id=?, bill_id=?, purchase_id=? WHERE payment_id=?";

        return CRUDUtill.execute(sql,
                payment.getPaymentType(),
                payment.getTotalPayment(),
                payment.getPaidAmount(),
                payment.getPendingAmount(),
                payment.getPaymentDate(),
                payment.getUserID(),
                payment.getBillID(),
                payment.getPurchaseID(),
                payment.getPaymentID()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException {
        String sql = "DELETE FROM Payment WHERE payment_id=?";
        return CRUDUtill.execute(sql, id);
    }

    @Override
    public List<Payment> getAll() throws SQLException {
        String sql = "SELECT * FROM Payment ORDER BY payment_date DESC";
        ResultSet rs = CRUDUtill.execute(sql);

        List<Payment> list = new ArrayList<>();

        while (rs.next()) {
            list.add(new Payment(
                    rs.getString("payment_id"),
                    rs.getString("payment_type"),
                    rs.getDouble("total_payment"),
                    rs.getDouble("paid_amount"),
                    rs.getDouble("pending_amount"),
                    rs.getDate("payment_date").toLocalDate(),
                    rs.getString("user_id"),
                    rs.getString("bill_id"),
                    rs.getString("purchase_id")
            ));
        }
        return list;
    }

    @Override
    public List<String> getAllIDs() throws SQLException {
        String sql = "SELECT payment_id FROM Payment ORDER BY payment_id";
        ResultSet rs = CRUDUtill.execute(sql);

        List<String> list = new ArrayList<>();

        while (rs.next()) {
            list.add(rs.getString("payment_id"));
        }
        return list;
    }

    @Override
    public String generateNextID() throws SQLException {
        String sql = "SELECT payment_id FROM Payment ORDER BY payment_id DESC LIMIT 1";
        ResultSet rs = CRUDUtill.execute(sql);

        if (rs.next()) {
            String lastID = rs.getString("payment_id");

            String prefix = lastID.replaceAll("[0-9]", "");
            int num = Integer.parseInt(lastID.replaceAll("[^0-9]", ""));
            num++;

            return prefix + String.format("%03d", num);
        } else {
            return "PAY001";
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
    public Payment search(String ID, String id) throws SQLException {
        return null;
    }

    @Override
    public boolean delete(String ID, String id) throws SQLException {
        return false;
    }
}