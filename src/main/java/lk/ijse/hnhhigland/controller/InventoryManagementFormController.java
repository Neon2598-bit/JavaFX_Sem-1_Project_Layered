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
import lk.ijse.hnhhigland.bo.custom.InventoryBO;
import lk.ijse.hnhhigland.bo.custom.impl.InventoryBOImpl;
import lk.ijse.hnhhigland.dto.ProductDTO;
import lk.ijse.hnhhigland.view.tdm.ProductTM;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;

public class InventoryManagementFormController implements Initializable {
    public TextField itemName;
    public TextField itemUnitPrice;
    public TextField itemCostPrice;
    public TextField itemQuantity;
    public TextField itemReOrderLevel;
    public TextField itemCategoryName;
    public TableView tblInventory;
    public TableColumn colItemID;
    public TableColumn colCategoryID;
    public TableColumn colItemName;
    public TableColumn colQty;
    public TableColumn colUnitPrice;
    public TableColumn colCostPrice;
    public TableColumn colCategoryName;
    public TableColumn colReOrderLevel;
    public ComboBox cmbCategoryID;
    public ComboBox cmbItemID;

    private final InventoryBO inventoryBO = (InventoryBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.INVENTORY);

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

    public void btnAddItem(ActionEvent actionEvent) throws SQLException {

        if (!validInputs()) return;

        try {
            String id = cmbItemID.getValue().toString();
            String name = itemName.getText();
            double unitPrice = Double.parseDouble(itemUnitPrice.getText());
            double costPrice = Double.parseDouble(itemCostPrice.getText());
            int quantity = Integer.parseInt(itemQuantity.getText());
            int reOrderLevel = Integer.parseInt(itemReOrderLevel.getText());
            String categoryID = cmbCategoryID.getValue().toString();

            // Check if category exists
            boolean categoryExists = inventoryBO.isExistCategory(categoryID);

            if (!categoryExists) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Category Not Found");
                alert.setHeaderText("The selected category does not exist");
                alert.setContentText("Please add the category first using 'Manage Categories' button.");
                alert.showAndWait();
                return;
            }

            ProductDTO product = new ProductDTO(id, name, unitPrice, costPrice, categoryID, quantity, reOrderLevel);

            boolean itemAdded = inventoryBO.saveProduct(product);

            if (itemAdded) {
                new Alert(Alert.AlertType.INFORMATION, "Product has been added successfully!").show();
                clearFields();
                loadAll();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed To Save Item").show();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database Error: " + e.getMessage()).show();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    public void btnClearField(ActionEvent actionEvent) {
        clearFields();
    }

    private void clearFields() {
        itemName.clear();
        itemUnitPrice.clear();
        itemCostPrice.clear();
        itemQuantity.clear();
        itemReOrderLevel.clear();
        itemCategoryName.clear();
        try {
            loadAll();
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Error refreshing data: " + e.getMessage()).show();
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colItemID.setCellValueFactory(new PropertyValueFactory<>("itemID"));
        colCategoryID.setCellValueFactory(new PropertyValueFactory<>("categoryID"));
        colItemName.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("qty"));
        colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colCostPrice.setCellValueFactory(new PropertyValueFactory<>("costPrice"));
        colCategoryName.setCellValueFactory(new PropertyValueFactory<>("categoryName"));
        colReOrderLevel.setCellValueFactory(new PropertyValueFactory<>("reorderLevel"));

        // Add listener to category combo box to auto-load category name
        cmbCategoryID.setOnAction(event -> {
            if (cmbCategoryID.getValue() != null) {
                loadCategoryName();
            }
        });

        try {
            loadAll();
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database Error: " + e.getMessage()).show();
        }
    }

    private void loadTable() throws SQLException {
        List<ProductTM> productList = inventoryBO.getAllProducts();
        ObservableList<ProductTM> productObservableList = FXCollections.observableList(productList);
        tblInventory.setItems(productObservableList);
    }

    private boolean validInputs() {

        if (cmbItemID.getValue() == null || cmbItemID.getValue().toString().isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Please select or enter an Item ID").show();
            return false;
        }

        if (!cmbItemID.getValue().toString().matches("^PRO\\d+$")) {
            new Alert(Alert.AlertType.ERROR, "Invalid Item ID\nFormat: PRO followed by numbers (e.g., PRO001, PRO1, PRO1234)").show();
            return false;
        }

        if (cmbCategoryID.getValue() == null || cmbCategoryID.getValue().toString().isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Please select a Category ID").show();
            return false;
        }

        if (!cmbCategoryID.getValue().toString().matches("^CAT\\d+$")) {
            new Alert(Alert.AlertType.ERROR, "Invalid Category ID\nFormat: CAT followed by numbers (e.g., CAT001, CAT1, CAT123)").show();
            return false;
        }

        if (itemName.getText().isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Please Fill The Item Name").show();
            return false;
        }

        if (itemUnitPrice.getText().isEmpty() || itemCostPrice.getText().isEmpty() ||
                itemQuantity.getText().isEmpty() || itemReOrderLevel.getText().isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Please fill all required fields").show();
            return false;
        }

        try {
            double unitPrice = Double.parseDouble(itemUnitPrice.getText());
            double costPrice = Double.parseDouble(itemCostPrice.getText());
            int quantity = Integer.parseInt(itemQuantity.getText());
            int reOrderLevel = Integer.parseInt(itemReOrderLevel.getText());

            if (unitPrice <= 0 || costPrice <= 0) {
                new Alert(Alert.AlertType.ERROR, "Prices must be greater than zero").show();
                return false;
            }

            if (quantity < 0 || reOrderLevel < 0) {
                new Alert(Alert.AlertType.ERROR, "Quantity and Re-Order Level cannot be negative").show();
                return false;
            }

            if (quantity < reOrderLevel) {
                new Alert(Alert.AlertType.WARNING, "Warning: Quantity is less than Re-Order Level").showAndWait();
            }

        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Prices, Quantity and Re-Order Level must be numeric").show();
            return false;
        }
        return true;
    }

    public void btnSearchItem(ActionEvent actionEvent) {

        try {
            if (cmbItemID.getValue() == null || cmbItemID.getValue().toString().isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Please select an Item ID").show();
                return;
            }

            String id = cmbItemID.getValue().toString();

            ProductDTO product = inventoryBO.searchProduct(id);

            if (product == null) {
                new Alert(Alert.AlertType.ERROR, "Product Not Found").show();
                return;
            }

            cmbCategoryID.setValue(product.getItemCategoryID());
            itemName.setText(product.getItemName());
            itemUnitPrice.setText(String.valueOf(product.getItemUnitPrice()));
            itemCostPrice.setText(String.valueOf(product.getItemCostPrice()));
            itemQuantity.setText(String.valueOf(product.getItemQuantity()));
            itemReOrderLevel.setText(String.valueOf(product.getReOrderLevel()));

            // Load category name
            String categoryName = inventoryBO.getCategoryName(product.getItemCategoryID());
            itemCategoryName.setText(categoryName != null ? categoryName : "");

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database Error: " + e.getMessage()).show();
        }
    }

    public void btnUpdateItem(ActionEvent actionEvent) {
        try {

            if (!validInputs()) return;

            String id = cmbItemID.getValue().toString();
            String categoryID = cmbCategoryID.getValue().toString();
            String name = itemName.getText();
            double unitPrice = Double.parseDouble(itemUnitPrice.getText());
            double costPrice = Double.parseDouble(itemCostPrice.getText());
            int quantity = Integer.parseInt(itemQuantity.getText());
            int reOrderLevel = Integer.parseInt(itemReOrderLevel.getText());

            ProductDTO existProduct = inventoryBO.searchProduct(id);

            if (existProduct == null) {
                new Alert(Alert.AlertType.ERROR, "Product Not Found").show();
                return;
            }

            if (!inventoryBO.isExistCategory(categoryID)) {
                new Alert(Alert.AlertType.ERROR, "Category does not exist. Please add it first.").show();
                return;
            }

            ProductDTO productUpdated = new ProductDTO(id, name, unitPrice, costPrice, categoryID, quantity, reOrderLevel);

            boolean updateSuccess = inventoryBO.updateProduct(productUpdated);

            if (updateSuccess) {
                new Alert(Alert.AlertType.INFORMATION, "Product Updated Successfully").show();
                clearFields();
                loadAll();
            } else {
                new Alert(Alert.AlertType.ERROR, "Product Not Updated").show();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database Error: " + e.getMessage()).show();
        }
    }

    public void btnDeleteItem(ActionEvent actionEvent) {

        if (!LoginPageFormController.SessionManager.isOwner()) {
            new Alert(Alert.AlertType.ERROR, "Only Owner can delete customers").show();
            return;
        }

        try {
            if (cmbItemID.getValue() == null || cmbItemID.getValue().toString().isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Please select an Item ID").show();
                return;
            }

            String id = cmbItemID.getValue().toString();

            ProductDTO product = inventoryBO.searchProduct(id);

            if (product == null) {
                new Alert(Alert.AlertType.ERROR, "Product Not Found").show();
                return;
            }

            Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
            confirmAlert.setTitle("Confirm Delete");
            confirmAlert.setHeaderText("Delete Product");
            confirmAlert.setContentText("Are you sure you want to delete this product?");

            if (confirmAlert.showAndWait().get() != ButtonType.OK) {
                return;
            }

            boolean deleted = inventoryBO.deleteProduct(id);

            if (deleted) {
                new Alert(Alert.AlertType.INFORMATION, "Product Deleted Successfully").show();
                clearFields();
                loadAll();
            } else {
                new Alert(Alert.AlertType.ERROR, "Product Not Deleted").show();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database Error: " + e.getMessage()).show();
        }
    }

    public void btnManageCategories(ActionEvent actionEvent) {
        try {
            loadFormInNewWindow("/view/CategoryManagement.fxml", "Category Management");

            loadCategoryIDs();

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to refresh categories: " + e.getMessage()).show();
        }
    }

    private void loadIDs() throws SQLException {
        List<String> listItemId = inventoryBO.getAllProductIDs();
        ObservableList<String> itemIdList = FXCollections.observableArrayList(listItemId);
        cmbItemID.setItems(itemIdList);

        loadCategoryIDs();
    }

    private void loadCategoryIDs() throws SQLException {
        List<String> listCategoryID = inventoryBO.getProductCategoryIDs();
        ObservableList<String> categoryIdList = FXCollections.observableArrayList(listCategoryID);
        cmbCategoryID.setItems(categoryIdList);
    }

    private void loadCategoryName() {
        try {
            if (cmbCategoryID.getValue() != null && !cmbCategoryID.getValue().toString().isEmpty()) {
                String categoryID = cmbCategoryID.getValue().toString();
                String categoryName = inventoryBO.getCategoryName(categoryID);

                if (categoryName != null) {
                    itemCategoryName.setText(categoryName);
                } else {
                    itemCategoryName.setText("");
                    new Alert(Alert.AlertType.WARNING, "Category name not found for ID: " + categoryID).show();
                }
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Error loading category name: " + e.getMessage()).show();
        }
    }

    private void generateProductID() throws SQLException {
        String id = inventoryBO.generateNextProductID();
        cmbItemID.setValue(id);
    }

    private void loadAll() throws SQLException {
        generateProductID();
        loadIDs();
        loadTable();
    }
}