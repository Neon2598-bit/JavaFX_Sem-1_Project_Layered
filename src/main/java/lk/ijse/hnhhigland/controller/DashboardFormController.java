package lk.ijse.hnhhigland.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import lk.ijse.hnhhigland.bo.custom.BOFactory;
import lk.ijse.hnhhigland.bo.custom.DashboardBO;
import lk.ijse.hnhhigland.bo.custom.impl.DashboardBOImpl;
import lk.ijse.hnhhigland.dto.UserDTO;
import lk.ijse.hnhhigland.thread.StockMonitorThread;
import lk.ijse.hnhhigland.utill.StockAlert;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class DashboardFormController implements Initializable {

    public Label lblReOrderLevel;
    public Label lblCustomerCount;
    public Label lblItemCount;
    public Label lblSupplierCount;
    public Label lblWelcomUser;
    private StockMonitorThread stockMonitorThread;
    @FXML
    private BorderPane mainPane;

    private final DashboardBO dashboardBO = (DashboardBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.DASHBOARD);

    // Method to load forms dynamically into center
    private void loadForm(String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            AnchorPane formPane = loader.load();

            // Make the loaded form responsive
            AnchorPane.setTopAnchor(formPane, 0.0);
            AnchorPane.setBottomAnchor(formPane, 0.0);
            AnchorPane.setLeftAnchor(formPane, 0.0);
            AnchorPane.setRightAnchor(formPane, 0.0);

            // Set to center of BorderPane
            mainPane.setCenter(formPane);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnCustomerManagement(javafx.event.ActionEvent event) {
        loadForm("/view/Customer-Management.fxml");
    }

    @FXML
    void btnInventoryManagement(javafx.event.ActionEvent event) {
        loadForm("/view/Inventory-Management.fxml");
    }

    @FXML
    void btnPurchaseManagement(javafx.event.ActionEvent event) {
        loadForm("/view/Purchase-Management.fxml");
    }

    @FXML
    void btnSupplierManagement(javafx.event.ActionEvent event) {
        loadForm("/view/Supplier-Management.fxml");
    }

    @FXML
    void btnExpenseManagement(javafx.event.ActionEvent event) {
        loadForm("/view/Expenses-Page.fxml");
    }

    @FXML
    void btnBillManagementSystem(javafx.event.ActionEvent event) {
        loadForm("/view/Billing-Page.fxml");
    }

    @FXML
    void btnReportManagement(javafx.event.ActionEvent event) {
        loadForm("/view/Report-Page.fxml");
    }

    @FXML
    void btnPaymentManagement(javafx.event.ActionEvent event) {
        loadForm("/view/Payments-Page.fxml");
    }

    @FXML
    void btnLogOut(javafx.event.ActionEvent event) {
        // Handle logout
        System.exit(0);
    }

    public void GoToGenerateBill(MouseEvent mouseEvent) {
        loadForm("/view/Bill-Item-Page.fxml");
    }

    public void GoToInventory(MouseEvent mouseEvent) {
        loadForm("/view/Inventory-Management.fxml");
    }

    public void GoToReports(MouseEvent mouseEvent) {
        loadForm("/view/Report-Page.fxml");
    }

    public void clickGoToDashboard(MouseEvent mouseEvent) {
        try {
            ((Node)(mouseEvent.getSource())).getScene().getWindow().hide();
            Stage stage = new Stage();
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Dashboard-Form.fxml"))));
            stage.setFullScreen(true);

            stage.show();
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    private void startStockMonitoring() {
        if (stockMonitorThread == null || !stockMonitorThread.isAlive()) {
            stockMonitorThread = new StockMonitorThread(lblReOrderLevel);
            stockMonitorThread.start();
            System.out.println("Stock monitoring thread started");
        }
    }

    public void loadWelcomeMessage() {
        UserDTO currentUser = LoginPageFormController.SessionManager.getCurrentUser();
        String name = currentUser.getUserName();
        lblWelcomUser.setText("Welcome, " + name +"!");
    }

    private void loadDashboardCounts () throws SQLException {
        int customerCount = dashboardBO.getAllCustomerIDs().size();
        lblCustomerCount.setText(String.valueOf(customerCount));

        int itemCount = dashboardBO.getAllProductIDs().size();
        lblItemCount.setText(String.valueOf(itemCount));

        int supplierCount = dashboardBO.getAllSupplierIDs().size();
        lblSupplierCount.setText(String.valueOf(supplierCount));
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        startStockMonitoring();
        loadWelcomeMessage();
        StockAlert stockAlert = new StockAlert();
        stockAlert.checkLowStockItems();

        try {
            loadDashboardCounts();
        } catch (SQLException e) {
            e.printStackTrace();

            lblCustomerCount.setText("0");
            lblItemCount.setText("0");
            lblSupplierCount.setText("0");
        }
    }
}