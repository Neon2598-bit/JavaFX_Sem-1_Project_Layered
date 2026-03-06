package lk.ijse.hnhhigland.dao.custom;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public interface MonthlyProfitDAO extends SuperDAO{
    ResultSet getExpensesByDateRange(LocalDate startDate, LocalDate endDate) throws SQLException;
}
