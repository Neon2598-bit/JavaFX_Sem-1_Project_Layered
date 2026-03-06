package lk.ijse.hnhhigland.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.hnhhigland.bo.custom.BOFactory;
import lk.ijse.hnhhigland.bo.custom.ReportBO;
import lk.ijse.hnhhigland.bo.custom.impl.ReportBOImpl;
import lk.ijse.hnhhigland.dao.custom.MonthlyProfitDAO;
import lk.ijse.hnhhigland.dao.custom.QueryDAO;
import lk.ijse.hnhhigland.dao.custom.impl.QueryDAOImpl;
import lk.ijse.hnhhigland.dto.DailyDataDTO;
import lk.ijse.hnhhigland.dto.DailyProfitDTO;
import lk.ijse.hnhhigland.dao.custom.impl.MonthlyProfitDAOImpl;
import lk.ijse.hnhhigland.utill.DailyProfitService;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.view.JasperViewer;

import java.io.InputStream;
import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.Month;
import java.time.YearMonth;
import java.time.format.TextStyle;
import java.util.*;

public class MonthlyProfitFormController implements Initializable {

    @FXML
    private ComboBox<String> cmbMonth;
    @FXML
    private ComboBox<Integer> cmbYear;
    @FXML
    private Button btnGenerate;
    @FXML
    private Button btnPrint;

    // Summary Labels
    @FXML
    private Label lblTotalRevenue;
    @FXML
    private Label lblTotalCost;
    @FXML
    private Label lblTotalExpenses;
    @FXML
    private Label lblNetProfit;
    @FXML
    private Label lblAvgDailyProfit;
    @FXML
    private Label lblProfitMargin;
    @FXML
    private Label lblBestDay;

    // Daily Profit Table
    @FXML
    private TableView<DailyProfitDTO> tblDailyProfit;
    @FXML
    private TableColumn<DailyProfitDTO, String> colDate;
    @FXML
    private TableColumn<DailyProfitDTO, String> colDay;
    @FXML
    private TableColumn<DailyProfitDTO, String> colRevenue;
    @FXML
    private TableColumn<DailyProfitDTO, String> colCost;
    @FXML
    private TableColumn<DailyProfitDTO, String> colExpenses;
    @FXML
    private TableColumn<DailyProfitDTO, String> colProfit;
    @FXML
    private TableColumn<DailyProfitDTO, String> colMargin;

    private final DecimalFormat currencyFormat = new DecimalFormat("#,##0.00");
    private final DecimalFormat percentFormat = new DecimalFormat("0.00");

    private final ReportBO reportBO = (ReportBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.REPORT);
    private final DailyProfitService dailyProfitService = new DailyProfitService();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setupComboBoxes();
        setupTableColumns();
        setupButtonActions();
        setDefaultValues();
    }

    private void setupComboBoxes() {
        // Populate months
        ObservableList<String> months = FXCollections.observableArrayList();
        for (Month month : Month.values()) {
            months.add(month.getDisplayName(TextStyle.FULL, Locale.ENGLISH));
        }
        cmbMonth.setItems(months);

        // Populate years (current year and past 5 years)
        ObservableList<Integer> years = FXCollections.observableArrayList();
        int currentYear = LocalDate.now().getYear();
        for (int i = currentYear; i >= currentYear - 5; i--) {
            years.add(i);
        }
        cmbYear.setItems(years);
    }

    private void setupTableColumns() {
        // Daily Profit Table
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colDay.setCellValueFactory(new PropertyValueFactory<>("dayOfWeek"));
        colRevenue.setCellValueFactory(new PropertyValueFactory<>("revenueFormatted"));
        colCost.setCellValueFactory(new PropertyValueFactory<>("costFormatted"));
        colExpenses.setCellValueFactory(new PropertyValueFactory<>("expensesFormatted"));
        colProfit.setCellValueFactory(new PropertyValueFactory<>("profitFormatted"));
        colMargin.setCellValueFactory(new PropertyValueFactory<>("marginFormatted"));

        // Apply custom cell factory for profit column to show colors
        colProfit.setCellFactory(column -> new TableCell<DailyProfitDTO, String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(item);
                    DailyProfitDTO dto = getTableView().getItems().get(getIndex());
                    if (dto.getProfit() >= 0) {
                        setStyle("-fx-text-fill: #10B981; -fx-font-weight: bold;");
                    } else {
                        setStyle("-fx-text-fill: #EF4444; -fx-font-weight: bold;");
                    }
                }
            }
        });
    }

    private void setupButtonActions() {
        btnGenerate.setOnAction(event -> generateReport());
        btnPrint.setOnAction(event -> printReport());
    }

    private void setDefaultValues() {
        // Set current month and year as default
        LocalDate now = LocalDate.now();
        cmbMonth.getSelectionModel().select(now.getMonthValue() - 1);
        cmbYear.getSelectionModel().select(Integer.valueOf(now.getYear()));
    }

    private void generateReport() {
        if (cmbMonth.getValue() == null || cmbYear.getValue() == null) {
            showAlert(Alert.AlertType.WARNING, "Selection Required",
                    "Please select both month and year.");
            return;
        }

        try {
            int monthIndex = cmbMonth.getSelectionModel().getSelectedIndex() + 1;
            int year = cmbYear.getValue();

            YearMonth yearMonth = YearMonth.of(year, monthIndex);

            // Load daily profit data
            List<DailyProfitDTO> dailyProfits = getDailyProfitData(yearMonth);
            ObservableList<DailyProfitDTO> dailyObservableList =
                    FXCollections.observableArrayList(dailyProfits);
            tblDailyProfit.setItems(dailyObservableList);

            // Calculate and display summary
            updateSummary(dailyProfits);

            showAlert(Alert.AlertType.INFORMATION, "Success",
                    "Report generated successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Database Error",
                    "Failed to generate report: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Error",
                    "An unexpected error occurred: " + e.getMessage());
        }
    }

    private void updateSummary(List<DailyProfitDTO> dailyProfits) {
        double totalRevenue = 0;
        double totalCost = 0;
        double totalExpenses = 0;
        double maxProfit = Double.NEGATIVE_INFINITY;
        String bestDay = "-";

        for (DailyProfitDTO dto : dailyProfits) {
            totalRevenue += dto.getRevenue();
            totalCost += dto.getCost();
            totalExpenses += dto.getExpenses();

            // Only consider days with actual sales (revenue > 0)
            if (dto.getRevenue() > 0 && dto.getProfit() > maxProfit) {
                maxProfit = dto.getProfit();
                bestDay = dto.getDate() + " (" + dto.getDayOfWeek() + ")";
            }
        }

        double netProfit = totalRevenue - totalCost - totalExpenses;
        double avgDailyProfit = dailyProfits.isEmpty() ? 0 : netProfit / dailyProfits.size();
        double profitMargin = totalRevenue == 0 ? 0 : (netProfit / totalRevenue) * 100;

        // Update labels
        lblTotalRevenue.setText("Rs. " + currencyFormat.format(totalRevenue));
        lblTotalCost.setText("Rs. " + currencyFormat.format(totalCost));
        lblTotalExpenses.setText("Rs. " + currencyFormat.format(totalExpenses));

        lblNetProfit.setText("Rs. " + currencyFormat.format(netProfit));
        lblNetProfit.setStyle(netProfit >= 0 ?
                "-fx-text-fill: #10B981;" : "-fx-text-fill: #EF4444;");

        lblAvgDailyProfit.setText("Rs. " + currencyFormat.format(avgDailyProfit));
        lblProfitMargin.setText(percentFormat.format(profitMargin) + "%");
        lblBestDay.setText(bestDay);
    }

    private void printReport() {
        // Check if report is generated
        if (tblDailyProfit.getItems().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "No Data",
                    "Please generate the report first before printing.");
            return;
        }

        String month = cmbMonth.getValue();
        String year = cmbYear.getValue().toString();
        String revenue = lblTotalRevenue.getText();
        String totalCost = lblTotalCost.getText();
        String totalExpenses = lblTotalExpenses.getText();
        String netProfit = lblNetProfit.getText();
        String avgDailyProfit = lblAvgDailyProfit.getText();
        String profitMargin = lblProfitMargin.getText();
        String bestDay = lblBestDay.getText();

        ObservableList<DailyProfitDTO> tableData = tblDailyProfit.getItems();

        reportBO.monthlyPrintReport(month,year,revenue,totalCost,totalExpenses,netProfit,avgDailyProfit,profitMargin,bestDay,tableData);
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    public List<DailyProfitDTO> getDailyProfitData(YearMonth yearMonth) throws SQLException {
        LocalDate startDate = yearMonth.atDay(1);
        LocalDate endDate = yearMonth.atEndOfMonth();

        ResultSet salesRs   = reportBO.getSalesByDateRange(startDate, endDate);
        ResultSet expenseRs = reportBO.getExpensesByDateRange(startDate, endDate);

        List<DailyDataDTO> salesData = dailyProfitService.mapSalesResultSet(salesRs);
        dailyProfitService.mergeExpensesIntoSalesData(salesData, expenseRs);

        return dailyProfitService.buildDailyProfitDTOs(salesData, startDate, endDate);
    }
}