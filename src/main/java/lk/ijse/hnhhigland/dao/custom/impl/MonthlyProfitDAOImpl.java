package lk.ijse.hnhhigland.dao.custom.impl;

import lk.ijse.hnhhigland.dao.custom.MonthlyProfitDAO;
import lk.ijse.hnhhigland.utill.CRUDUtill;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class MonthlyProfitDAOImpl implements MonthlyProfitDAO {

    @Override
    public ResultSet getExpensesByDateRange(LocalDate startDate, LocalDate endDate) throws SQLException {
        String expenseQuery =
                "SELECT " +
                        "    expense_date, " +
                        "    COALESCE(SUM(amount), 0) AS daily_expense " +
                        "FROM Expense " +
                        "WHERE expense_date BETWEEN ? AND ? " +
                        "GROUP BY expense_date";

        return CRUDUtill.execute(expenseQuery, startDate, endDate);
    }
}