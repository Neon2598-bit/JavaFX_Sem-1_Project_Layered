package lk.ijse.hnhhigland.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.hnhhigland.bo.custom.BOFactory;
import lk.ijse.hnhhigland.bo.custom.CustomerBO;
import lk.ijse.hnhhigland.bo.custom.impl.CustomerBOImpl;
import lk.ijse.hnhhigland.dto.CustomerDTO;

import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;

public class CustomerManagementFormController implements Initializable {

    @FXML
    public TextField customerID;
    @FXML
    public TextField customerName;
    @FXML
    public TextField customerAddress;
    @FXML
    public TextField customerPhone;
    @FXML
    public ComboBox<String> customerDec;
    public TableColumn colID;
    public TableColumn colName;
    public TableColumn colAddress;
    public TableColumn colPhone;
    public TableColumn colDescription;
    public TableView tblCustomer;
    public ComboBox searchCustomerID;

    private final CustomerBO  customerBO = (CustomerBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.CUSTOMER);


    public void btnAddCustomer(ActionEvent actionEvent) {

        if (!validCustomerDetails()) return;

        String id = customerID.getText();
        String name = customerName.getText();
        String address = customerAddress.getText();
        String phone = customerPhone.getText();
        String description = customerDec.getValue();

        CustomerDTO customer = new CustomerDTO(id, name, address, phone, description);

        try {
            boolean check = customerBO.saveCustomer(customer);

            if (check) {
                System.out.println("Customer has been saved successfully");
                new Alert(Alert.AlertType.INFORMATION, "Customer Added Successfully").show();
                loadAll();
            }else{
                System.out.println("Customer has not been saved successfully");
                new Alert(Alert.AlertType.ERROR, "Customer Not Added").show();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database Error"+ e.getMessage()).show();
        }
    }

    public void btnClear(ActionEvent actionEvent) {
        clearFields();
    }

    private void clearFields() {
        customerName.clear();
        customerAddress.clear();
        customerPhone.clear();
        customerDec.setValue(null);
    }

    private void loadTale () throws SQLException {
        List<CustomerDTO> list = customerBO.getAllCustomer();
        ObservableList <CustomerDTO>customerObservableList = FXCollections.observableArrayList(list);
        tblCustomer.setItems(customerObservableList);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colID.setCellValueFactory((new PropertyValueFactory<>("customerID")));
        colName.setCellValueFactory((new PropertyValueFactory<>("customerName")));
        colAddress.setCellValueFactory((new PropertyValueFactory<>("customerAddress")));
        colPhone.setCellValueFactory((new PropertyValueFactory<>("customerPhone")));
        colDescription.setCellValueFactory((new PropertyValueFactory<>("customerDescription")));

        // Load customer description options
        loadCustomerDescriptionOptions();

        setupTableSelectionListener();

        try {
            loadTale();
            loadID();
            generateNextID();
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database Error"+ e.getMessage()).show();
        }
    }

    private void loadCustomerDescriptionOptions() {
        ObservableList<String> descriptionOptions = FXCollections.observableArrayList(
                "Normal Customer",
                "Item Loaned Customer"
        );
        customerDec.setItems(descriptionOptions);
    }

    public void btnSearchCustomer(ActionEvent actionEvent) {
        String id = searchCustomerID.getValue().toString();

        if (id != null) {

            try {
                CustomerDTO customer = customerBO.searchCustomer(id);

                if (customer != null) {
                    customerName.setText(customer.getCustomerName());
                    customerAddress.setText(customer.getCustomerAddress());
                    customerPhone.setText(customer.getCustomerPhone());
                    customerDec.setValue(customer.getCustomerDescription());
                } else {
                    new Alert(Alert.AlertType.INFORMATION, "Customer Not Found").show();
                }
            } catch (SQLException e) {
                new Alert(Alert.AlertType.ERROR, "Database Error" + e.getMessage()).show();
            }
        }
    }

    public void btnUpdateCustomer(ActionEvent actionEvent) {

        if (!validCustomerDetails()) return;

        String id = searchCustomerID.getValue().toString();
        String name = customerName.getText();
        String address = customerAddress.getText();
        String phone = customerPhone.getText();
        String description = customerDec.getValue();

        CustomerDTO customer = new CustomerDTO(id, name, address, phone, description);

        try {
            boolean exist = customerBO.searchCustomer(id) != null;

            if (!exist) {
                new Alert(Alert.AlertType.INFORMATION, "Customer Not Found").show();
                return;
            }

            boolean updated = customerBO.updateCustomer(customer);

            if (updated) {
                new Alert(Alert.AlertType.INFORMATION, "Customer Updated").show();
                loadAll();
            }else{
                new Alert(Alert.AlertType.ERROR, "Customer Not Updated").show();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database Error"+ e.getMessage()).show();
        }
    }

    public void btnDeleteCustomer(ActionEvent actionEvent) {
        String id = searchCustomerID.getValue().toString();

        if (!LoginPageFormController.SessionManager.isOwner()) {
            new Alert(Alert.AlertType.ERROR, "Only Owner can delete customers").show();
            return;
        }

        try {
            boolean exist = customerBO.searchCustomer(id) != null;

            if (!exist) {
                new Alert(Alert.AlertType.INFORMATION, "Customer Not Found").show();
                return;
            }

            boolean deleted = customerBO.deleteCustomer(id);

            if (deleted) {
                new Alert(Alert.AlertType.INFORMATION, "Customer Deleted").show();
                loadAll();
            }else{
                new Alert(Alert.AlertType.ERROR, "Customer Not Deleted").show();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database Error/nIf You Are Trying To Delete A Customer.../nNeed to delete customer from the billing too"+ e.getMessage()).show();
        }
    }

    private void loadID() throws SQLException {
        List<String> list = customerBO.getAllCustomerIDs();
        ObservableList<String> customerIDList = FXCollections.observableArrayList(list);
        searchCustomerID.setItems(customerIDList);
    }

    public void generateNextID () throws SQLException {
        String id = customerBO.generateNextCustomerID();
        customerID.setText(id);
    }

    public void loadAll () throws SQLException {
        loadID();
        loadTale();
        generateNextID();
    }

    public boolean validCustomerDetails () {
        if (customerID.getText().isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Customer ID cannot be empty").show();
            customerID.requestFocus();
            return false;
        }

        if (customerName.getText().isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Customer Name cannot be empty").show();
            customerName.requestFocus();
            return false;
        }

        if (customerAddress.getText().isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Customer Address cannot be empty").show();
            customerAddress.requestFocus();
            return false;
        }

        if (customerPhone.getText().isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Phone Number cannot be empty").show();
            customerPhone.requestFocus();
            return false;
        }

        String phone = customerPhone.getText().trim();
        if (phone.length() != 10) {
            new Alert(Alert.AlertType.ERROR, "Phone Number must be exactly 10 digits").show();
            customerPhone.requestFocus();
            return false;
        }

        if (!phone.matches("\\d{10}")) {
            new Alert(Alert.AlertType.ERROR, "Phone Number must contain only digits").show();
            customerPhone.requestFocus();
            return false;
        }

        if (customerDec.getValue() == null || customerDec.getValue().isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Please select a Customer Description").show();
            customerDec.requestFocus();
            return false;
        }

        return true;
    }

    private void setupTableSelectionListener () {
        tblCustomer.getSelectionModel().selectedItemProperty().addListener((obs, odlSelection, newSelection) -> {
            if (newSelection != null) {
                CustomerDTO selectedCustomer = (CustomerDTO) newSelection;
                customerID.setText(selectedCustomer.getCustomerID());
                customerName.setText(selectedCustomer.getCustomerName());
                customerAddress.setText(selectedCustomer.getCustomerAddress());
                customerPhone.setText(selectedCustomer.getCustomerPhone());
                customerDec.setValue(selectedCustomer.getCustomerDescription());

                // Also update the combo box to show the selected customer ID
                searchCustomerID.setValue(selectedCustomer.getCustomerID());
            }
        });
    }
}