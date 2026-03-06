package lk.ijse.hnhhigland.dao.custom;

import lk.ijse.hnhhigland.view.tdm.ProductTM;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

public interface QueryDAO extends SuperDAO{
    ResultSet getDailySalesData(Date selectedDate) throws SQLException;
    ResultSet getSalesByDateRange(LocalDate startDate, LocalDate endDate) throws SQLException;
    List<ProductTM> getAll() throws SQLException;
}
