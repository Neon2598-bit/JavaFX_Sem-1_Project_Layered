package lk.ijse.hnhhigland.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import lk.ijse.hnhhigland.bo.custom.BOFactory;
import lk.ijse.hnhhigland.bo.custom.PlaceOrderBO;
import lk.ijse.hnhhigland.bo.custom.SuperBO;
import lk.ijse.hnhhigland.bo.custom.impl.PlaceOrderBOImpl;
import lk.ijse.hnhhigland.dto.BillDTO;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

public class BillingPageFormController implements Initializable {
    public ComboBox txtUserID;
    public DatePicker dtpBillDate;
    public ComboBox cmbBillID;
    public ComboBox cmbCustomerID;

    private final PlaceOrderBO placeOrderBO = (PlaceOrderBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.PLACE_ORDER);

    public void btnSaveBillDetails(ActionEvent actionEvent) {

        if (!isBillValid()) return;

        try {
            BillDTO bill = new BillDTO(
                    cmbBillID.getValue().toString(),
                    dtpBillDate.getValue(),
                    cmbCustomerID.getValue().toString(),
                    txtUserID.getValue().toString()
            );

            boolean saved = placeOrderBO.saveBill(bill);

            if (saved) {
                new Alert(Alert.AlertType.INFORMATION, "Bill Saved Successfully!").show();
                generateBillID();
                clearFields();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to save bill!").show();
            }

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }

    }

    public void btnDeleteBillDetails(ActionEvent actionEvent) {
        try {
            boolean deleted = placeOrderBO.deleteBill(cmbBillID.getValue().toString());

            if (deleted) {
                new Alert(Alert.AlertType.INFORMATION, "Bill Deleted!").show();
                loadUserIDs();
                clearFields();
            } else {
                new Alert(Alert.AlertType.ERROR, "Delete Failed!").show();
            }

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    public void btnUpdateBillDetails(ActionEvent actionEvent) {

        if (!isBillValid()) return;

        try {
            BillDTO bill = new BillDTO(
                    cmbBillID.getValue().toString(),
                    dtpBillDate.getValue(),
                    cmbCustomerID.getValue().toString(),
                    txtUserID.getValue().toString()
            );

            boolean updated = placeOrderBO.updateBill(bill);

            if (updated) {
                new Alert(Alert.AlertType.INFORMATION, "Bill Updated!").show();
                clearFields();
                loadUserIDs();
            } else {
                new Alert(Alert.AlertType.ERROR, "Update Failed!").show();
            }

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }

    }

    public void btnClearFields(ActionEvent actionEvent) {
        clearFields();
    }

    public void btnGenerateBill(ActionEvent actionEvent) throws IOException {
        Stage stage = new Stage();
        stage.setScene (new Scene(FXMLLoader.load(getClass().getResource("/view/Bill-Item-Page.fxml"))));
        stage.show();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        try {
            loadUserIDs();
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private boolean isBillValid() {
        if (cmbCustomerID.getValue() == null || cmbBillID.getValue() == null || txtUserID.getValue() == null) {
            new Alert(Alert.AlertType.ERROR, "All fields are required!").show();
            return false;
        }

        if (dtpBillDate.getValue() == null) {
            new Alert(Alert.AlertType.ERROR, "Please select a date!").show();
        }
        return true;
    }

    private void loadUserIDs() throws SQLException {

        List<String> userIDs = placeOrderBO.getAllUserIDs();
        ObservableList<String> userList = FXCollections.observableArrayList(userIDs);
        txtUserID.setItems(userList);

        List<String> customerIDs = placeOrderBO.getAllCustomerIDs();
        ObservableList<String> customerList = FXCollections.observableArrayList(customerIDs);
        cmbCustomerID.setItems(customerList);

        List<String> billIDs = placeOrderBO.getAllBillIDs();
        ObservableList<String> billList = FXCollections.observableArrayList(billIDs);
        cmbBillID.setItems(billList);

        generateBillID();

    }

    private void generateBillID() throws SQLException {
        cmbBillID.setValue(placeOrderBO.generateNextBillID());
    }

    private void clearFields() {
        txtUserID.getSelectionModel().clearSelection();
        dtpBillDate.setValue(LocalDate.now());
        cmbCustomerID = null;
    }
}
