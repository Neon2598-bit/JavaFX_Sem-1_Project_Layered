package lk.ijse.hnhhigland.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import lk.ijse.hnhhigland.bo.custom.BOFactory;
import lk.ijse.hnhhigland.bo.custom.SupplierBO;
import lk.ijse.hnhhigland.bo.custom.impl.SupplierBOImpl;
import lk.ijse.hnhhigland.dto.SupplierDTO;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;

public class SupplierManagementFormController implements Initializable {

    @FXML
    public TextField txtsupName;
    @FXML
    public TextField txtsupAddress;
    @FXML
    public TableColumn supId;
    public TableColumn supName;
    public TableColumn supAddress;
    @FXML
    public TableColumn supPhone;
    @FXML
    public TextField txtsupPhoneNum;
    public TableView tblSupplier;
    public ComboBox cmbSupplierID;

    private final SupplierBO supplierBO = (SupplierBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.SUPPLIER);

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


    public void btnAddSupplier(ActionEvent actionEvent) {
        if (!validInputs()) return;
        try {
            SupplierDTO supplier = new SupplierDTO(
                    cmbSupplierID.getValue().toString(),
                    txtsupName.getText(),
                    txtsupAddress.getText(),
                    txtsupPhoneNum.getText()
            );

            boolean result = supplierBO.saveSupplier(supplier);

            if (result) {
                new Alert(Alert.AlertType.INFORMATION, "Supplier Added Successfully!").show();
                loadAll();
            }else {
                new Alert(Alert.AlertType.ERROR, "Failed to Add Supplier.").show();
            }

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database Error: " + e.getMessage()).show();
        }
    }

    public void btnSearchSupplier(ActionEvent actionEvent) {
        try {
            SupplierDTO supplier = supplierBO.searchSupplier(cmbSupplierID.getValue().toString());

            if (supplier != null) {
                txtsupName.setText(supplier.getSupplierName());
                txtsupAddress.setText(supplier.getSupplierAddress());
                txtsupPhoneNum.setText(supplier.getSupplierPhone());
            } else {
                new Alert(Alert.AlertType.WARNING, "Supplier Not Found").show();
            }

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database Error: " + e.getMessage()).show();
        }
    }

    public void btnUpdateSupplier(ActionEvent actionEvent) {
        if (!validInputs()) return;
        try {
            SupplierDTO supplier = new SupplierDTO(
                    cmbSupplierID.getValue().toString(),
                    txtsupName.getText(),
                    txtsupAddress.getText(),
                    txtsupPhoneNum.getText()
            );

            boolean result = supplierBO.updateSupplier(supplier);

            if (result) {
                new Alert(Alert.AlertType.INFORMATION, "Supplier Updated Successfully!").show();
                loadAll();
            }else {
                new Alert(Alert.AlertType.ERROR, "Update Failed!").show();
            }

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database Error: " + e.getMessage()).show();
        }
    }

    public void btnDeleteSupplier(ActionEvent actionEvent) {
        try {
            boolean result = supplierBO.deleteSupplier(cmbSupplierID.getValue().toString());

            if (result) {
                new Alert(Alert.AlertType.INFORMATION, "Supplier Deleted.").show();
                loadAll();
            }else {
                new Alert(Alert.AlertType.ERROR, "Delete Failed").show();
            }

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    public void btnClearFields(ActionEvent actionEvent) {
        txtsupName.clear();
        txtsupAddress.clear();
        txtsupPhoneNum.clear();
    }

    public void btnGoSupItemPage(ActionEvent actionEvent) throws IOException {
        loadFormInNewWindow("/view/Sup-Item-Page.fxml", "Supplier Item Page");
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        supId.setCellValueFactory(new PropertyValueFactory<>("supplierID"));
        supName.setCellValueFactory(new PropertyValueFactory<>("supplierName"));
        supAddress.setCellValueFactory(new PropertyValueFactory<>("supplierAddress"));
        supPhone.setCellValueFactory(new PropertyValueFactory<>("supplierPhone"));

        try {
            loadAll();
        }catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database Error: " + e.getMessage()).show();
        }
    }

    private boolean validInputs () {
        if (txtsupName.getText().isEmpty() || txtsupAddress.getText().isEmpty() || txtsupPhoneNum.getText().isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "All fields are required fill").show();
            return false;
        }

        if (cmbSupplierID.getValue() == null) {
            new Alert(Alert.AlertType.ERROR, "Please select a supplier ID").show();
            return false;
        }

        String phone = txtsupPhoneNum.getText().trim();
        if (phone.length() != 10) {
            new Alert(Alert.AlertType.ERROR, "Phone Number must be exactly 10 digits").show();
            txtsupPhoneNum.requestFocus();
            return false;
        }

        if (!phone.matches("\\d{10}")) {
            new Alert(Alert.AlertType.ERROR, "Phone Number must contain only digits").show();
            txtsupPhoneNum.requestFocus();
            return false;
        }
        return true;
    }

    private void loadTable() throws SQLException {
        List<SupplierDTO> list = supplierBO.getAllSupplier();
        ObservableList <SupplierDTO> supplierObservableList = FXCollections.observableArrayList(list);
        tblSupplier.setItems(supplierObservableList);
    }

    private void loadIDs() throws SQLException {
        cmbSupplierID.getItems().addAll(supplierBO.getAllSupplierIDs());
    }

    private void generateSupplierID () throws SQLException {
        String id = supplierBO.generateNextSupplierID();
        cmbSupplierID.setValue(id);
    }

    private void loadAll () throws SQLException {
        generateSupplierID();
        loadTable();
        loadIDs();
    }
}
