package lk.ijse.hnhhigland.bo.custom.impl;

import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import lk.ijse.hnhhigland.bo.custom.ReportBO;
import lk.ijse.hnhhigland.dao.custom.DAOFactory;
import lk.ijse.hnhhigland.dao.custom.MonthlyProfitDAO;
import lk.ijse.hnhhigland.dao.custom.QueryDAO;
import lk.ijse.hnhhigland.dto.DailyProfitDTO;
import lk.ijse.hnhhigland.view.tdm.DailySalesTM;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.view.JasperViewer;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class ReportBOImpl implements ReportBO {
    private final QueryDAO queryDAO = (QueryDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.QUERY);
    private final MonthlyProfitDAO monthlyProfitDAO = (MonthlyProfitDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.MONTHLY_PROFIT);

    @Override
    public ResultSet getDailySalesData(Date selectedDate) throws SQLException {
        return queryDAO.getDailySalesData(selectedDate);
    }

    @Override
    public ResultSet getSalesByDateRange(LocalDate startDate, LocalDate endDate) throws SQLException {
        return queryDAO.getSalesByDateRange(startDate, endDate);
    }

    @Override
    public ResultSet getExpensesByDateRange(LocalDate startDate, LocalDate endDate) throws SQLException {
        return monthlyProfitDAO.getExpensesByDateRange(startDate, endDate);
    }

    @Override
    public void monthlyPrintReport(String month, String year, String revenue, String totalCost, String totalExpenses, String netProfit, String avgDailyProfit, String profitMargin, String bestDay, ObservableList<DailyProfitDTO> tableData) {
        try {
            // 1. Load the JRXML file (put it in src/main/resources/reports/)
            InputStream reportStream = getClass().getResourceAsStream("/jasper/MonthlyProfitReport.jrxml");
            JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);

            // 2. Create parameters map - Get values directly from UI labels
            Map<String, Object> parameters = new HashMap<>();
            parameters.put("month", month);
            parameters.put("year", year);
            parameters.put("totalRevenue", revenue);
            parameters.put("totalCost", totalCost);
            parameters.put("totalExpenses", totalExpenses);
            parameters.put("netProfit", netProfit);
            parameters.put("avgDailyProfit", avgDailyProfit);
            parameters.put("profitMargin", profitMargin);
            parameters.put("bestDay", bestDay);

            // 3. Get data from table - Just use the items already in the TableView
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(tableData);

            // 4. Fill the report
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);

            // 5. Show the report in a viewer
            JasperViewer.viewReport(jasperPrint, false);

        } catch (Exception e) {
            e.printStackTrace();
            new Alert (Alert.AlertType.ERROR,
                    "Failed to generate report: " + e.getMessage());
        }
    }

    @Override
    public void dailySalesReport(String date, String totalSales, String totalBills, String avgBill, String totalItems, ObservableList<DailySalesTM> salesList, DatePicker reportDatePicker) {
        try {
            InputStream reportStream = getClass().getResourceAsStream("/jasper/DailySalesReport.jrxml");

            if (reportStream == null) {
                new Alert(Alert.AlertType.ERROR,"Failed to load report!");
                return;
            }

            JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);

            Map<String, Object> params = new HashMap<>();
            params.put ("ReportDate", date);
            params.put ("TotalSales", totalSales);
            params.put ("TotalBills", totalBills);
            params.put ("AvgBill", avgBill);
            params.put ("TotalItems", totalItems);

            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(salesList);

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, dataSource);

            String outputPath = "DailySalesReport" + reportDatePicker.getValue()+".pdf";
            JasperExportManager.exportReportToPdfFile(jasperPrint, outputPath);

            new Alert(Alert.AlertType.CONFIRMATION,"Report printed successfully!");

            Desktop.getDesktop().open(new File(outputPath));

        } catch (JRException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR,"Error printing report: " + e.getMessage());
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR,"Failed to open report file!");
        }
    }
}
