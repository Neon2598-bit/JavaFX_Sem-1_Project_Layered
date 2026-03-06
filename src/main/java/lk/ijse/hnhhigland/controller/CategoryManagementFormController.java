package lk.ijse.hnhhigland.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;
import lk.ijse.hnhhigland.bo.custom.BOFactory;
import lk.ijse.hnhhigland.bo.custom.InventoryBO;
import lk.ijse.hnhhigland.bo.custom.impl.InventoryBOImpl;
import lk.ijse.hnhhigland.dto.CategoryDTO;

import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;

public class CategoryManagementFormController implements Initializable {
    public ComboBox<String> cmbCategoryID;
    public TextField txtCategoryName;
    public ListView<String> listViewCategories;

    private final InventoryBO inventoryBO = (InventoryBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.INVENTORY);

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            loadAll();
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database Error: " + e.getMessage()).show();
        }
    }

    public void btnAddCategory(ActionEvent actionEvent) {
        try {
            if (!validInputs()) return;

            String categoryID = cmbCategoryID.getValue();
            String categoryName = txtCategoryName.getText().trim();

            // Check if category already exists
            if (inventoryBO.isExistCategory(categoryID)) {
                new Alert(Alert.AlertType.ERROR, "Category ID already exists!").show();
                return;
            }

            CategoryDTO categoryDTO = new CategoryDTO(categoryID, categoryName);
            boolean saved = inventoryBO.saveCategory(categoryDTO);

            if (saved) {
                new Alert(Alert.AlertType.INFORMATION, "Category Added Successfully!").show();
                clearFields();
                loadAll();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to Add Category").show();
            }

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database Error: " + e.getMessage()).show();
        }
    }

    public void btnSearchCategory(ActionEvent actionEvent) {
        try {
            if (cmbCategoryID.getValue() == null || cmbCategoryID.getValue().isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Please select a Category ID").show();
                return;
            }

            String categoryID = cmbCategoryID.getValue();
            CategoryDTO categoryDTO = inventoryBO.searchCategory(categoryID);

            if (categoryDTO != null) {
                txtCategoryName.setText(categoryDTO.getCategoryName());
            } else {
                new Alert(Alert.AlertType.ERROR, "Category Not Found").show();
            }

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database Error: " + e.getMessage()).show();
        }
    }

    public void btnUpdateCategory(ActionEvent actionEvent) {
        try {
            if (!validInputs()) return;

            String categoryID = cmbCategoryID.getValue();
            String categoryName = txtCategoryName.getText().trim();

            // Check if category exists
            if (!inventoryBO.isExistCategory(categoryID)) {
                new Alert(Alert.AlertType.ERROR, "Category does not exist!").show();
                return;
            }

            CategoryDTO categoryDTO = new CategoryDTO(categoryID, categoryName);
            boolean updated = inventoryBO.updateCategory(categoryDTO);

            if (updated) {
                new Alert(Alert.AlertType.INFORMATION, "Category Updated Successfully!").show();
                clearFields();
                loadAll();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to Update Category").show();
            }

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database Error: " + e.getMessage()).show();
        }
    }

    public void btnDeleteCategory(ActionEvent actionEvent) {
        try {
            if (cmbCategoryID.getValue() == null || cmbCategoryID.getValue().isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Please select a Category ID").show();
                return;
            }

            String categoryID = cmbCategoryID.getValue();

            // Check if category exists
            if (!inventoryBO.isExistCategory(categoryID)) {
                new Alert(Alert.AlertType.ERROR, "Category does not exist!").show();
                return;
            }

            // Check if category is being used by products
            if (inventoryBO.isInUseCategory(categoryID)) {
                new Alert(Alert.AlertType.ERROR,
                        "Cannot delete this category!\nIt is being used by one or more products.").show();
                return;
            }

            Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
            confirmAlert.setTitle("Confirm Delete");
            confirmAlert.setHeaderText("Delete Category");
            confirmAlert.setContentText("Are you sure you want to delete this category?");

            if (confirmAlert.showAndWait().get() != ButtonType.OK) {
                return;
            }

            boolean deleted = inventoryBO.deleteCategory(categoryID);

            if (deleted) {
                new Alert(Alert.AlertType.INFORMATION, "Category Deleted Successfully!").show();
                clearFields();
                loadAll();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to Delete Category").show();
            }

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database Error: " + e.getMessage()).show();
        }
    }

    public void btnClear(ActionEvent actionEvent) {
        clearFields();
    }

    public void btnClose(ActionEvent actionEvent) {
        Stage stage = (Stage) cmbCategoryID.getScene().getWindow();
        stage.close();
    }

    private void clearFields() {
        txtCategoryName.clear();
        try {
            generateCategoryID();
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to generate ID: " + e.getMessage()).show();
        }
    }

    private boolean validInputs() {
        if (cmbCategoryID.getValue() == null || cmbCategoryID.getValue().isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Please select or enter a Category ID").show();
            return false;
        }

        if (!cmbCategoryID.getValue().matches("^CAT\\d+$")) {
            new Alert(Alert.AlertType.ERROR,
                    "Invalid Category ID\nFormat: CAT followed by numbers (e.g., CAT001, CAT1, CAT123)").show();
            return false;
        }

        if (txtCategoryName.getText().trim().isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Please enter a Category Name").show();
            return false;
        }

        return true;
    }

    private void loadCategoryIDs() throws SQLException {
        List<String> categoryIDs = inventoryBO.getAllCategoryIDs();
        ObservableList<String> categoryList = FXCollections.observableArrayList(categoryIDs);
        cmbCategoryID.setItems(categoryList);
    }

    private void generateCategoryID() throws SQLException {
        String nextID = inventoryBO.generateNextCategoryID();
        cmbCategoryID.setValue(nextID);
    }

    private void loadCategoryListView() throws SQLException {
        List<CategoryDTO> categories = inventoryBO.getAllCategories();
        ObservableList<String> categoryDisplay = FXCollections.observableArrayList();

        for (CategoryDTO categoryDTO : categories) {
            categoryDisplay.add(categoryDTO.getCategoryID() + " - " + categoryDTO.getCategoryName());
        }

        listViewCategories.setItems(categoryDisplay);
    }

    private void loadAll() throws SQLException {
        generateCategoryID();
        loadCategoryIDs();
        loadCategoryListView();
    }
}