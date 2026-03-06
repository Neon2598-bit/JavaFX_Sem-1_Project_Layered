package lk.ijse.hnhhigland.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.hnhhigland.bo.custom.BOFactory;
import lk.ijse.hnhhigland.bo.custom.PlaceOrderBO;
import lk.ijse.hnhhigland.bo.custom.impl.PlaceOrderBOImpl;
import lk.ijse.hnhhigland.db.DBConnection;
import lk.ijse.hnhhigland.dto.ProductDTO;
import lk.ijse.hnhhigland.dto.SaleItemDTO;
import lk.ijse.hnhhigland.view.tdm.BillItemTM;
import net.sf.jasperreports.engine.*;
import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;

public class BillItemPageFormController implements Initializable {

    @FXML public ComboBox<String> billIdCombo;
    @FXML public ComboBox<String> itemNameCombo;
    @FXML public TextField itemIdField;
    @FXML public TextField qtyField;
    @FXML public TextField unitPriceField;
    @FXML public TextField discountField;
    @FXML public Button addItemBtn;
    @FXML public Button clearBtn;
    @FXML public TableView<BillItemTM> billItemsTable;
    @FXML public TableColumn<BillItemTM, String> colItemId;
    @FXML public TableColumn<BillItemTM, String> colItemName;
    @FXML public TableColumn<BillItemTM, Integer> colQty;
    @FXML public TableColumn<BillItemTM, Double> colUnitPrice;
    @FXML public TableColumn<BillItemTM, Double> colDiscount;
    @FXML public TableColumn<BillItemTM, Double> colSubTotal;
    @FXML public Label subtotalLabel;
    @FXML public Label discountLabel;
    @FXML public Label totalLabel;
    @FXML public Button saveBillBtn;
    @FXML public Button resetBillBtn;
    @FXML public Button printBill;

    private final PlaceOrderBO placeOrderBO = (PlaceOrderBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.PLACE_ORDER);

    private ObservableList<BillItemTM> billItems = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setupTable();
        loadData();
        qtyField.setText("1");
        discountField.setText("0");
    }

    private void setupTable() {
        colItemId.setCellValueFactory(new PropertyValueFactory<>("itemId"));
        colItemName.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colDiscount.setCellValueFactory(new PropertyValueFactory<>("discount"));
        colSubTotal.setCellValueFactory(new PropertyValueFactory<>("subTotal"));
        billItemsTable.setItems(billItems);
    }

    private void loadData() {
        try {
            // Load Bill IDs
            List<String> billIds = placeOrderBO.getAllBillIDs();
            billIdCombo.setItems(FXCollections.observableArrayList(billIds));
            if (!billIds.isEmpty()) {
                billIdCombo.setValue(billIds.get(billIds.size() - 1));
            }

            // CHANGED: Load Item Names instead of Item IDs
            List<String> itemNames = placeOrderBO.getAllProductNames();
            itemNameCombo.setItems(FXCollections.observableArrayList(itemNames));
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Error", "Failed to load data: " + e.getMessage());
        }
    }

    @FXML
    public void onItemSelected(ActionEvent event) {
        // CHANGED: Now we get the selected item name and populate item ID
        String selectedItemName = itemNameCombo.getValue();
        if (selectedItemName != null) {
            try {
                ProductDTO product = placeOrderBO.searchProductByName(selectedItemName);
                if (product != null) {
                    itemIdField.setText(product.getItemID());  // CHANGED: Set Item ID
                    unitPriceField.setText(String.format("Rs. %.2f", product.getItemCostPrice()));
                }
            } catch (SQLException e) {
                showAlert(Alert.AlertType.ERROR, "Error", "Failed to load item details");
            }
        }
    }

    @FXML
    public void onAddItem(ActionEvent event) {
        if (!validateInputs()) {
            return;
        }

        try {
            // CHANGED: Get values from the swapped fields
            String itemId = itemIdField.getText();
            String itemName = itemNameCombo.getValue();
            int quantity = Integer.parseInt(qtyField.getText());
            double unitPrice = Double.parseDouble(unitPriceField.getText().replace("Rs. ", ""));
            double discountPercent = Double.parseDouble(discountField.getText());

            double discountAmount = calculateDiscountAmount(unitPrice, quantity, discountPercent);
            double subTotal = calculateItemSubTotal(unitPrice, quantity, discountPercent);

            if (searchQuantity(itemId, quantity)) return;

            BillItemTM newItem = new BillItemTM(itemId, itemName, quantity, unitPrice, discountAmount, subTotal);

            boolean itemExists = false;
            for (BillItemTM item : billItems) {
                if (item.getItemId().equals(itemId)) {
                    int newQty = item.getQuantity() + quantity;
                    double newDiscountAmount = calculateDiscountAmount(unitPrice, newQty, discountPercent);
                    double newSubTotal = calculateItemSubTotal(unitPrice, newQty, discountPercent);

                    item.setQuantity(newQty);
                    item.setDiscount(newDiscountAmount);
                    item.setSubTotal(newSubTotal);
                    billItemsTable.refresh();
                    itemExists = true;
                    break;
                }
            }

            if (!itemExists) {
                billItems.add(newItem);
            }

            calculateTotals();
            clearFields();
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Please enter valid numbers!");
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Error", "Failed to add item: " + e.getMessage());
        }
    }

    public double calculateItemSubTotal(double unitPrice, int quantity, double discountPercent) {
        double subtotal = unitPrice * quantity;
        double discountAmount = (subtotal * discountPercent) / 100;
        return subtotal - discountAmount;
    }

    public double calculateDiscountAmount(double unitPrice, int quantity, double discountPercent) {
        return (unitPrice * quantity * discountPercent) / 100;
    }

    @FXML
    public void onClear(ActionEvent event) {
        clearFields();
    }

    @FXML
    public void onSaveBill(ActionEvent event) {
        if (billIdCombo.getValue() == null || billIdCombo.getValue().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Please select a Bill ID!");
            return;
        }

        if (billItems.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Please add at least one item!");
            return;
        }
        System.out.println("Saving receipt for "+billIdCombo.getValue());
        String billID = billIdCombo.getValue();
        placeOrderBO.saveReceipt(billID, billItems);
        resetAll();
    }

    @FXML
    public void onResetAll(ActionEvent event) {
        resetAll();
    }

    private boolean searchQuantity(String itemId, int quantity) throws SQLException {
        ProductDTO product = placeOrderBO.searchProduct(itemId);

        if (quantity > product.getItemQuantity()) {
            showAlert(Alert.AlertType.ERROR, "Quantity Error",
                    "Not Enough Quantity! Available: " + product.getItemQuantity());
            return true;
        }
        return false;
    }

    private boolean validateInputs() {
        if (billIdCombo.getValue() == null || billIdCombo.getValue().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Please select a Bill ID!");
            return false;
        }

        // CHANGED: Validate item name combo instead of item ID
        if (itemNameCombo.getValue() == null || itemNameCombo.getValue().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Please select an Item Name!");
            return false;
        }

        return true;
    }

    private void calculateTotals() {
        double totalSubtotal = 0.0;
        double totalDiscount = 0.0;

        for (BillItemTM item : billItems) {
            totalSubtotal += item.getSubTotal() + item.getDiscount();
            totalDiscount += item.getDiscount();
        }

        double grandTotal = totalSubtotal - totalDiscount;

        subtotalLabel.setText(String.format("Rs. %.2f", totalSubtotal));
        discountLabel.setText(String.format("Rs. %.2f", totalDiscount));
        totalLabel.setText(String.format("Rs. %.2f", grandTotal));
    }

    private void clearFields() {
        // CHANGED: Clear item name combo and item ID field
        itemNameCombo.setValue(null);
        itemIdField.clear();
        qtyField.setText("1");
        unitPriceField.clear();
        discountField.setText("0");
    }

    private void resetAll() {
        billIdCombo.setValue(null);
        billItems.clear();
        clearFields();
        subtotalLabel.setText("Rs. 0.00");
        discountLabel.setText("Rs. 0.00");
        totalLabel.setText("Rs. 0.00");
        loadData();
    }

    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void onPrintBill(ActionEvent actionEvent) {
        String billId = billIdCombo.getValue();

        try {
            boolean isExist = placeOrderBO.searchSaleItem(billId);

            if (!isExist) {
                showAlert(Alert.AlertType.WARNING, "Bill Not Found", "Bill Not Found");
            } else {
                placeOrderBO.printBillPDF(billId);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } catch (JRException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to print bill: " + e.getMessage());
        }
    }
}