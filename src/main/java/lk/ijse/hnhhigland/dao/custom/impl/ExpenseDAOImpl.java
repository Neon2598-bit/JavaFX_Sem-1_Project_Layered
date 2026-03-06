package lk.ijse.hnhhigland.dao.custom.impl;

import lk.ijse.hnhhigland.dao.custom.ExpenseDAO;
import lk.ijse.hnhhigland.dto.ExpenseDTO;
import lk.ijse.hnhhigland.entity.Expense;
import lk.ijse.hnhhigland.utill.CRUDUtill;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ExpenseDAOImpl implements ExpenseDAO {

    @Override
    public boolean save(Expense expense) throws SQLException {
        String sql = "INSERT INTO Expense VALUES (?,?,?,?,?,?,?)";

        return CRUDUtill.execute(
                sql,
                expense.getExpenseID(),
                expense.getPaymentID(),
                expense.getExpenseType(),
                expense.getAmount(),
                expense.getExpenseDate(),
                expense.getDescription(),
                expense.getUserID()
        );
    }

    @Override
    public Expense search(String expenseID) throws SQLException {
        String sql = "SELECT * FROM Expense WHERE expense_id = ?";

        ResultSet rs = CRUDUtill.execute(sql, expenseID);

        if (rs.next()) {
            return new Expense(
                    rs.getString("expense_id"),
                    rs.getString("payment_id"),
                    rs.getString("expense_type"),
                    rs.getDouble("amount"),
                    rs.getDate("expense_date").toLocalDate(),
                    rs.getString("description"),
                    rs.getString("user_id")
            );
        }
        return null;
    }

    @Override
    public boolean update(Expense expense) throws SQLException {
        String sql = "UPDATE Expense SET payment_id=?, expense_type=?, amount=?, expense_date=?, description=?, user_id=? WHERE expense_id=?";

        return CRUDUtill.execute(
                sql,
                expense.getPaymentID(),
                expense.getExpenseType(),
                expense.getAmount(),
                expense.getExpenseDate(),
                expense.getDescription(),
                expense.getUserID(),
                expense.getExpenseID()
        );
    }

    @Override
    public boolean delete(String expenseID) throws SQLException {
        String sql = "DELETE FROM Expense WHERE expense_id=?";

        return CRUDUtill.execute(sql, expenseID);
    }

    @Override
    public List<Expense> getAll() throws SQLException {
        String sql = "SELECT * FROM Expense";

        ResultSet rs = CRUDUtill.execute(sql);
        List<Expense> list = new ArrayList<>();

        while (rs.next()) {
            list.add(new Expense(
                    rs.getString("expense_id"),
                    rs.getString("payment_id"),
                    rs.getString("expense_type"),
                    rs.getDouble("amount"),
                    rs.getDate("expense_date").toLocalDate(),
                    rs.getString("description"),
                    rs.getString("user_id")
            ));
        }

        return list;
    }

    @Override
    public List<String> getAllIDs() throws SQLException {
        String sql = "SELECT expense_id FROM Expense";
        ResultSet rs = CRUDUtill.execute(sql);
        List<String> list = new ArrayList<>();
        while (rs.next()) {
            list.add(rs.getString("expense_id"));
        }
        return list;
    }

    @Override
    public String generateNextID () throws SQLException {
        String sql = "SELECT expense_id FROM Expense ORDER BY expense_id DESC LIMIT 1";
        ResultSet rst = CRUDUtill.execute(sql);

        if (rst.next()) {
            String lastID = rst.getString("expense_id");

            String prefix = lastID.replaceAll("[0-9]","");
            int number = Integer.parseInt (lastID.replaceAll ("[^0-9]",""));
            number++;

            return prefix + String.format("%03d", number);
        } else {
            return "EXP001";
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
    public Expense search(String ID, String id) throws SQLException {
        return null;
    }

    @Override
    public boolean delete(String ID, String id) throws SQLException {
        return false;
    }
}
