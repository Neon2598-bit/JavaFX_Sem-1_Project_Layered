package lk.ijse.hnhhigland.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.hnhhigland.bo.custom.BOFactory;
import lk.ijse.hnhhigland.bo.custom.SupplierBO;
import lk.ijse.hnhhigland.bo.custom.impl.SupplierBOImpl;
import lk.ijse.hnhhigland.dto.SupItemDTO;
import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;


public class SupplierItemPageFormController implements Initializable {
    public TableColumn colItemId;
    public TableColumn colSupId;
    public TableView tblSupplierItem;
    public TextField txtUnitPrice;
    public TableColumn colUnitPrice;
    public ComboBox cmbItemId;
    public ComboBox cmbSupID;

    private final SupplierBO  supplierBO = (SupplierBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.SUPPLIER);

    public void btnAddSupplierItem(ActionEvent actionEvent) {
        if (!validInputs()) return;
        try {
            SupItemDTO supItem = new SupItemDTO(
                    cmbSupID.getValue().toString(),
                    cmbItemId.getValue().toString(),
                    Double.parseDouble(txtUnitPrice.getText())
            );

            boolean result = supplierBO.saveSupplierItem(supItem);

            if (result)
                new Alert(Alert.AlertType.INFORMATION, "Item Added to Supplier!").show();
            else
                new Alert(Alert.AlertType.ERROR, "Insert Failed!").show();

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    public void btnSearchSupplierItem(ActionEvent actionEvent) {
        try {
            SupItemDTO item = supplierBO.searchSupplierItem(
                    cmbSupID.getValue().toString(),
                    cmbItemId.getValue().toString()
            );

            if (item != null) {
                txtUnitPrice.setText(String.valueOf(item.getUnitPrice()));
            } else {
                new Alert(Alert.AlertType.WARNING, "Record Not Found").show();
            }

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    public void btnUpdateSupplierItem(ActionEvent actionEvent) {
        if (!validInputs()) return;
        try {
            SupItemDTO item = new SupItemDTO(
                    cmbSupID.getValue().toString(),
                    cmbItemId.getValue().toString(),
                    Double.parseDouble(txtUnitPrice.getText())
            );

            boolean result = supplierBO.updateSupplierItem(item);

            if (result)
                new Alert(Alert.AlertType.INFORMATION, "Updated!").show();
            else
                new Alert(Alert.AlertType.ERROR, "Update Failed!").show();

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    public void btnClearFields(ActionEvent actionEvent) {
        txtUnitPrice.clear();
        cmbItemId.setValue(null);
        cmbSupID.setValue(null);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colSupId.setCellValueFactory(new PropertyValueFactory<>("itemSupplierID"));
        colItemId.setCellValueFactory(new PropertyValueFactory<>("supplierItemID"));
        colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        try {
            loadTable();
            loadData();
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR,"Database Error"+ e.getMessage()).show();
        }
    }

    private boolean validInputs () {
        if (txtUnitPrice.getText().isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Please Fill The Unit Price").show();
            return false;
        }

        if (cmbItemId.getValue() == null || cmbSupID.getValue() == null) {
            new Alert(Alert.AlertType.ERROR, "Please Select The Item And Supplier").show();
            return false;
        }
        return true;
    }

    private void loadTable() throws SQLException {
        List <SupItemDTO> list = supplierBO.getAllSupplierItem();
        ObservableList <SupItemDTO> supItemObservableList = FXCollections.observableArrayList(list);
        tblSupplierItem.setItems(supItemObservableList);
    }

    public void btnDeleteSupplierItem(ActionEvent actionEvent) {
        try {
            boolean result = supplierBO.deleteSupplierItem(cmbSupID.getValue().toString(),cmbItemId.getValue().toString());

            if (result)
                new Alert(Alert.AlertType.INFORMATION, "Supplier Item Deleted.").show();
            else
                new Alert(Alert.AlertType.ERROR, "Delete Failed").show();

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private void loadData() throws SQLException {

        List <String> listSupID = supplierBO.getAllSupplierItemIDs();
        ObservableList <String> supIDList = FXCollections.observableArrayList(listSupID);
        cmbSupID.setItems(supIDList);

        if (!listSupID.isEmpty()) {
            cmbSupID.setValue(listSupID.get(listSupID.size() - 1));
        }

        List <String> listItemID = supplierBO.getAllProductIDs();
        ObservableList <String> itemIDList = FXCollections.observableArrayList(listItemID);
        cmbItemId.setItems(itemIDList);

        if (!listItemID.isEmpty()) {
            cmbItemId.setValue(listItemID.get(listItemID.size() - 1));
        }

    }
}
