package lk.ijse.hnhhigland.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import lk.ijse.hnhhigland.bo.custom.BOFactory;
import lk.ijse.hnhhigland.bo.custom.PurchasesBO;
import lk.ijse.hnhhigland.bo.custom.impl.PurchasesBOImpl;
import lk.ijse.hnhhigland.dto.PurchaseDTO;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;

public class PurchaseManagementFormController implements Initializable {
    public ComboBox cmbUserID;
    public DatePicker dtpPurchaseDate;
    public TableView tblPurchase;
    public TableColumn colPurchaseID;
    public TableColumn colUserID;
    public TableColumn colSupID;
    public TableColumn colPurchaseDate;
    public ComboBox cmbSupplierID;
    public ComboBox cmbPurchaseID;

    private final PurchasesBO purchasesBO = (PurchasesBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.PURCHASE);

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

    public void btnSearchPurchase(ActionEvent actionEvent) {
        try {
            PurchaseDTO purchase = purchasesBO.searchPurchases(cmbPurchaseID.getValue().toString());

            if (purchase != null) {
                cmbSupplierID.setValue(purchase.getSupplierID());
                dtpPurchaseDate.setValue(purchase.getPurchaseDate());
                cmbUserID.setValue(purchase.getUserID());
            } else {
                showAlert("Warning", "No purchase found!");
            }

        } catch (SQLException e) {
            showAlert("Error", e.getMessage());
        }
    }

    public void btnDeletePurchase(ActionEvent actionEvent) {
        try {
            boolean deleted = purchasesBO.deletePurchases(cmbPurchaseID.getValue().toString());

            if (deleted) {
                showAlert("Success", "Purchase Deleted Successfully!");
                loadAll();
                clearFields();
            } else {
                showAlert("Error", "Failed to delete purchase!");
            }

        } catch (SQLException e) {
            showAlert("Error", e.getMessage());
        }
    }

    public void btnClearFields(ActionEvent actionEvent) {
        clearFields();
    }

    public void btnPurchaseItem(ActionEvent actionEvent) throws IOException {
        loadFormInNewWindow("/view/Purchase-Item-Page.fxml", "Purchase Item Page");
    }

    public void btnAddPurchase(ActionEvent actionEvent) {

        if (!validInputs()) return;

        try {
            PurchaseDTO purchase = new PurchaseDTO(
                    cmbPurchaseID.getValue().toString(),
                    cmbSupplierID.getValue().toString(),
                    dtpPurchaseDate.getValue(),
                    cmbUserID.getValue().toString()
            );

            boolean saved = purchasesBO.savePurchases(purchase);

            if (saved) {
                showAlert("Success", "Purchase Added Successfully!");
                loadAll();
                clearFields();
            } else {
                showAlert("Error", "Failed to add purchase!");
            }

        } catch (SQLException e) {
            showAlert("Error", e.getMessage());
        }
    }

    public void btnUpdatePurchase(ActionEvent actionEvent) {

        if (!validInputs()) return;

        try {
            PurchaseDTO purchase = new PurchaseDTO(
                    cmbPurchaseID.getValue().toString(),
                    cmbSupplierID.getValue().toString(),
                    dtpPurchaseDate.getValue(),
                    cmbUserID.getValue().toString()
            );

            PurchaseDTO existPurchase = purchasesBO.searchPurchases(cmbPurchaseID.getValue().toString());

            if (existPurchase == null) {
                showAlert("Failed","Add Purchase First");
                return;
            }

            boolean updated = purchasesBO.updatePurchases(purchase);

            if (updated) {
                showAlert("Success", "Purchase Updated Successfully!");
                loadAll();
            } else {
                showAlert("Error", "Failed to update purchase!");
            }

        } catch (SQLException e) {
            showAlert("Error", e.getMessage());
        }
    }

    private void clearFields() {
        cmbSupplierID.setValue(null);
        cmbUserID.setValue(null);
        dtpPurchaseDate.setValue(null);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colPurchaseID.setCellValueFactory(new PropertyValueFactory<>("purchaseID"));
        colUserID.setCellValueFactory(new PropertyValueFactory<>("userID"));
        colSupID.setCellValueFactory(new PropertyValueFactory<>("supplierID"));
        colPurchaseDate.setCellValueFactory(new PropertyValueFactory<>("purchaseDate"));

        try {
            loadAll();
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private void loadTable () throws SQLException {
        List <PurchaseDTO> list = purchasesBO.getAllPurchases();
        ObservableList <PurchaseDTO> purchaseObservableList = FXCollections.observableArrayList(list);
        tblPurchase.setItems(purchaseObservableList);
    }

    private void loadIDs () throws SQLException {
        List <String> listUserID = purchasesBO.getAllUserIDs();
        ObservableList <String> userIdList = FXCollections.observableArrayList(listUserID);
        cmbUserID.setItems(userIdList);

        List <String> listSupplierID = purchasesBO.getAllSupplierIDs();
        ObservableList <String> supplierIdList = FXCollections.observableArrayList(listSupplierID);
        cmbSupplierID.setItems(supplierIdList);

        List <String> listPurchaseID = purchasesBO.getAllPurchaseIDs();
        ObservableList <String> purchaseIdList = FXCollections.observableArrayList(listPurchaseID);
        cmbPurchaseID.setItems(purchaseIdList);
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        alert.setTitle(title);
        alert.show();
    }

    private void generateIDs () throws SQLException {
        String purchaseID = purchasesBO.generateNextPurchaseID();
        String supID = purchasesBO.generateNextSupplierID();
        String userID = purchasesBO.generateNextUserID();

        cmbPurchaseID.setValue(purchaseID);
        cmbSupplierID.setValue(supID);
        cmbUserID.setValue(userID);
    }

    private boolean validInputs () {
        if (cmbPurchaseID.getValue() == null || cmbSupplierID.getValue() == null || cmbUserID.getValue() == null) {
            showAlert("Error", "Please fill all fields!");
            return false;
        }

        if (dtpPurchaseDate.getValue() == null) {
            showAlert("Error", "Please select a date!");
            return false;
        }
        return true;
    }

    private void loadAll () throws SQLException {
        generateIDs();
        loadTable();
        loadIDs();
    }
}
