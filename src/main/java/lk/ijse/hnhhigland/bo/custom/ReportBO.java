package lk.ijse.hnhhigland.bo.custom;

import javafx.collections.ObservableList;
import javafx.scene.control.DatePicker;
import lk.ijse.hnhhigland.dto.DailyProfitDTO;
import lk.ijse.hnhhigland.view.tdm.DailySalesTM;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Date;

public interface ReportBO extends SuperBO{
    ResultSet getDailySalesData(Date selectedDate) throws SQLException;
    ResultSet getSalesByDateRange(LocalDate startDate, LocalDate endDate) throws SQLException;
    ResultSet getExpensesByDateRange(LocalDate startDate, LocalDate endDate) throws SQLException;

    //Report
    void monthlyPrintReport(String month, String year, String revenue, String totalCost, String totalExpenses, String netProfit, String avgDailyProfit, String profitMargin, String bestDay, ObservableList<DailyProfitDTO> tableData);
    void dailySalesReport(String date, String totalSales, String totalBills, String avgBill, String totalItems, ObservableList<DailySalesTM> salesList, DatePicker reportDatePicker);
}
