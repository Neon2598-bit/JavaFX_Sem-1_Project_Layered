package lk.ijse.hnhhigland.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import java.io.IOException;

public class ReportPageFormController {

    // Method 1: Load in new window (recommended for reports)
    private void loadFormInNewWindow(String fxmlPath, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle(title);
            stage.setScene(new Scene(root));
            stage.setMaximized(true); // Open maximized for better view
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Error loading form: " + fxmlPath);
        }
    }

    @FXML
    public void btnDailySales(ActionEvent event) {
        // Option 1: Open in new window (RECOMMENDED for reports)
        loadFormInNewWindow("/view/Daily-Sales-Report.fxml", "Daily Sales Report");

        // Option 2: Replace current content (uncomment if preferred)
        // replaceContent("/view/Daily-Sales-Report.fxml");
    }

    @FXML
    public void btnMonthlyProfit(ActionEvent event) {
        // Option 1: Open in new window (RECOMMENDED for reports)
        loadFormInNewWindow("/view/Monthly-Profit.fxml", "Monthly Profit Report");

        // Option 2: Replace current content (uncomment if preferred)
        // replaceContent("/view/Monthly-Profit.fxml");
    }
}