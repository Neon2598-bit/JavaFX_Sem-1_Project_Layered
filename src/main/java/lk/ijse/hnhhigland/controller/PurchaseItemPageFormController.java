package lk.ijse.hnhhigland.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import lk.ijse.hnhhigland.bo.custom.BOFactory;
import lk.ijse.hnhhigland.bo.custom.PurchasesBO;
import lk.ijse.hnhhigland.bo.custom.impl.PurchasesBOImpl;
import lk.ijse.hnhhigland.dto.ProductDTO;
import lk.ijse.hnhhigland.dto.PurchaseItemDTO;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;

public class PurchaseItemPageFormController implements Initializable {
    public TextField txtQty;
    public TextField txtunitCost;
    public Text txtSubTotal;
    public TableColumn colPurchaseID;
    public TableColumn colItemID;
    public TableColumn colQuantity;
    public TableColumn colUnitCost;
    public TableColumn colSubTotal;
    public TableView tblPurchaseItem;
    public ComboBox cmbItemID;
    public ComboBox cmbPurchaseID;
    public TextField txtItemName;

    private final PurchasesBO purchasesBO = (PurchasesBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.PURCHASE);

    public void btnCalculateSubTotal(ActionEvent actionEvent) {
        int qty = Integer.parseInt(txtQty.getText());
        double unitCost = Double.parseDouble(txtunitCost.getText());
        double subTotal = qty * unitCost;
        txtSubTotal.setText(String.valueOf(subTotal));
    }

    public void btnAddPurchaseItem(ActionEvent actionEvent) {

        if (!isInputValid()) return;

        String purchaseID = cmbPurchaseID.getValue().toString();
        String itemID = cmbItemID.getValue().toString();
        int qty = Integer.parseInt(txtQty.getText());
        double unitCost = Double.parseDouble(txtunitCost.getText());
        double subTotal = Double.parseDouble(txtSubTotal.getText());

        try {
            purchasesBO.savePurchaseItems(purchaseID, itemID, qty, unitCost, subTotal);

            clearFields();
            loadTable();
        }catch (SQLException e){
            new Alert(Alert.AlertType.ERROR, "Something went wrong within the database!").show();
        }
    }

    public void btnSearchPurchaseItem(ActionEvent actionEvent) {
        try {
            String purchaseID = cmbPurchaseID.getValue().toString();
            String itemID = cmbItemID.getValue().toString();

            PurchaseItemDTO item = purchasesBO.searchPurchaseItem(purchaseID, itemID);

            if (item != null) {
                txtQty.setText(String.valueOf(item.getItemQuantity()));
                txtunitCost.setText(String.valueOf(item.getUnitPrice()));
                txtSubTotal.setText(String.valueOf(item.getSubTotal()));

                // Load item name
                ProductDTO product = purchasesBO.searchProduct(itemID);
                if (product != null) {
                    txtItemName.setText(product.getItemName());
                }
            } else {
                new Alert(Alert.AlertType.ERROR, "Purchase item not found!").show();
            }

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database Error "+ e.getMessage()).show();
        }
    }

    public void btnUpdatePurchaseItem(ActionEvent actionEvent) {

        if (!isInputValid()) return;

        String purchaseID = cmbPurchaseID.getValue().toString();
        String itemID = cmbItemID.getValue().toString();

        int newQty = Integer.parseInt(txtQty.getText());
        double unitCost = Double.parseDouble(txtunitCost.getText());

        try {
            purchasesBO.updatePurchaseItem(purchaseID, itemID, newQty, unitCost);

            loadTable();
        }catch (SQLException e){
            new Alert(Alert.AlertType.ERROR, "Something went wrong within the database!").show();
        }
    }

    public void btnDeletePurchaseItem(ActionEvent actionEvent) {

        String purchaseID = cmbPurchaseID.getValue().toString();
        String itemID = cmbItemID.getValue().toString();

        purchasesBO.deleteItemPurchase(purchaseID, itemID);

        clearFields();
        try {
            loadTable();
        }catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database Error "+ e.getMessage()).show();
            throw new RuntimeException(e);
        }
    }

    public void btnClearFields(ActionEvent actionEvent) {
        clearFields();
    }

    public void btnBack(ActionEvent actionEvent) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/view/Dashboard-Form.fxml"));
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setFullScreen(true);
            stage.show();

            ((Node)(actionEvent.getSource())).getScene().getWindow().hide();

        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR,"Error loading form: " + e.getMessage()).show();
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colPurchaseID.setCellValueFactory(new PropertyValueFactory<>("purchaseID"));
        colItemID.setCellValueFactory(new PropertyValueFactory<>("itemID"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("itemQuantity"));
        colUnitCost.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colSubTotal.setCellValueFactory(new PropertyValueFactory<>("subTotal"));
        try {
            loadTable();
            loadData();
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR,"Database Error"+ e.getMessage()).show();
        }
    }

    private void loadTable () throws SQLException {
        List <PurchaseItemDTO> list = purchasesBO.getAllPurchaseItems();
        ObservableList <PurchaseItemDTO> purchaseItemObservableList = FXCollections.observableArrayList(list);
        tblPurchaseItem.setItems(purchaseItemObservableList);
    }

    private void clearFields() {
        cmbPurchaseID=null;
        cmbItemID=null;
        txtQty.clear();
        txtunitCost.clear();
        txtSubTotal.setText("");
        txtItemName.clear();
    }

    private boolean isInputValid() {
        if (cmbPurchaseID.getValue() == null || cmbItemID.getValue() == null) {
            new Alert(Alert.AlertType.ERROR, "Please select a purchase ID and item ID!").show();
            return false;
        }

        if (txtQty.getText().isEmpty() || txtunitCost.getText().isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Please enter quantity and unit cost!").show();
            return false;
        }
        return true;
    }

    private void loadData () throws SQLException {

        List <String> purchaseIDs = purchasesBO.getAllPurchaseIDs();
        ObservableList <String> purchaseIDList = FXCollections.observableArrayList(purchaseIDs);
        cmbPurchaseID.setItems(purchaseIDList);

        List <String> itemIDs = purchasesBO.getAllProductIDs();
        ObservableList <String> itemIDList = FXCollections.observableArrayList(itemIDs);
        cmbItemID.setItems(itemIDList);

    }

    public void onItemIDSelected(ActionEvent actionEvent) {
        if (cmbItemID.getValue() != null) {
            try {
                String selectedItemID = cmbItemID.getValue().toString();
                ProductDTO product = purchasesBO.searchProduct(selectedItemID);

                if (product != null) {
                    txtItemName.setText(product.getItemName());
                    // Optionally auto-fill unit cost with cost price
                    txtunitCost.setText(String.valueOf(product.getItemCostPrice()));
                } else {
                    txtItemName.setText("");
                    new Alert(Alert.AlertType.WARNING, "Item Not Found").show();
                }
            } catch (SQLException e) {
                new Alert(Alert.AlertType.ERROR, "Database Error "+ e.getMessage()).show();
                txtItemName.setText("");
            }
        }
    }
}
