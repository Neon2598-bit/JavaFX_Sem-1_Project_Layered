package lk.ijse.hnhhigland.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.hnhhigland.bo.custom.BOFactory;
import lk.ijse.hnhhigland.bo.custom.ReportBO;
import lk.ijse.hnhhigland.bo.custom.impl.ReportBOImpl;
import lk.ijse.hnhhigland.dao.custom.QueryDAO;
import lk.ijse.hnhhigland.dao.custom.impl.QueryDAOImpl;
import lk.ijse.hnhhigland.view.tdm.DailySalesTM;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.sql.*;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

public class DailySalesReportFormController implements Initializable {

    // Date Picker
    @FXML
    private DatePicker reportDatePicker;

    // Buttons
    @FXML
    private Button btnGenerate;
    @FXML
    private Button btnPrint;

    // Summary Labels
    @FXML
    private Label lblTotalSales;
    @FXML
    private Label lblTotalBills;
    @FXML
    private Label lblAvgBill;
    @FXML
    private Label lblTotalItems;
    @FXML
    private Label lblFooterTotal;

    // Table View
    @FXML
    private TableView<DailySalesTM> tblSalesDetails;
    @FXML
    private TableColumn<DailySalesTM, String> colBillId;
    @FXML
    private TableColumn<DailySalesTM, String> colBillTime;
    @FXML
    private TableColumn<DailySalesTM, String> colCustomerName;
    @FXML
    private TableColumn<DailySalesTM, Integer> colItemCount;
    @FXML
    private TableColumn<DailySalesTM, Double> colTotalAmount;
    @FXML
    private TableColumn<DailySalesTM, String> colPaymentStatus;
    @FXML
    private TableColumn<DailySalesTM, String> colCashier;

    // Observable List for table data
    private ObservableList<DailySalesTM> salesList = FXCollections.observableArrayList();

    private final ReportBO reportBO = (ReportBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.REPORT);

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // Set today's date as default
        reportDatePicker.setValue(LocalDate.now());

        // Setup table columns
        colBillId.setCellValueFactory(new PropertyValueFactory<>("billId"));
        colBillTime.setCellValueFactory(new PropertyValueFactory<>("billTime"));
        colCustomerName.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        colItemCount.setCellValueFactory(new PropertyValueFactory<>("itemCount"));
        colTotalAmount.setCellValueFactory(new PropertyValueFactory<>("totalAmount"));
        colPaymentStatus.setCellValueFactory(new PropertyValueFactory<>("paymentStatus"));
        colCashier.setCellValueFactory(new PropertyValueFactory<>("cashier"));

        // Format currency columns
        colTotalAmount.setCellFactory(column -> new TableCell<DailySalesTM, Double>() {
            @Override
            protected void updateItem(Double item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(String.format("Rs. %.2f", item));
                }
            }
        });

        // Button actions
        btnGenerate.setOnAction(event -> generateReport());
        btnPrint.setOnAction(event -> printReport());

        // Load today's report automatically
        generateReport();
    }
    private void generateReport() {
        // Get selected date
        LocalDate selectedDate = reportDatePicker.getValue();

        if (selectedDate == null) {
            showAlert("Please select a date!");
            return;
        }

        // Clear previous data
        salesList.clear();

        try {
            // Get data from Model
            ResultSet rs = reportBO.getDailySalesData(Date.valueOf(selectedDate));

            // Variables for summary calculation
            double totalSales = 0;
            int totalBills = 0;
            int totalItems = 0;

            while (rs.next()) {
                String billId = rs.getString("bill_id");
                String billTime = rs.getString("bill_time");
                String customerName = rs.getString("customer_name");
                int itemCount = rs.getInt("item_count");
                double totalAmount = rs.getDouble("total_amount");
                String paymentStatus = rs.getString("payment_status");
                String cashier = rs.getString("cashier");

                // Add to table using DTO
                salesList.add(new DailySalesTM(billId, billTime, customerName,
                        itemCount, totalAmount, paymentStatus, cashier));

                // Calculate summaries
                totalSales += totalAmount;
                totalBills++;
                totalItems += itemCount;
            }

            // Update table
            tblSalesDetails.setItems(salesList);

            // Update summary labels
            lblTotalSales.setText(String.format("Rs. %.2f", totalSales));
            lblTotalBills.setText(String.valueOf(totalBills));
            lblAvgBill.setText(totalBills > 0 ? String.format("Rs. %.2f", totalSales / totalBills) : "Rs. 0.00");
            lblTotalItems.setText(String.valueOf(totalItems));
            lblFooterTotal.setText(String.format("Rs. %.2f", totalSales));

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Error loading report: " + e.getMessage());
        }
    }
    private void printReport() {
        if (salesList.isEmpty()) {
            showAlert("No data to print!");
            return;
        }
        String date = reportDatePicker.getValue().toString();
        String totalSales = lblTotalSales.getText();
        String totalBills = lblTotalBills.getText();
        String avgBill = lblAvgBill.getText();
        String totalItems = lblTotalItems.getText();

        reportBO.dailySalesReport(date,totalSales,totalBills,avgBill,totalItems,salesList,reportDatePicker);


    }
    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
