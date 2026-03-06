package lk.ijse.hnhhigland.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.hnhhigland.bo.custom.BOFactory;
import lk.ijse.hnhhigland.bo.custom.PaymentBO;
import lk.ijse.hnhhigland.bo.custom.impl.PaymentBOImpl;
import lk.ijse.hnhhigland.dto.PaymentDTO;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

public class PaymentsPageFormController implements Initializable {

    public ComboBox<String> cmbPaymentType;
    public TextField txtPaymentAmount;
    public ComboBox<String> cmbUserID;
    public DatePicker dtpPaymentDate;
    public ComboBox<String> cmbPurchaseID;
    public TextField txtPaidAmount;
    public TextField txtPendings;
    public ComboBox<String> cmbBillID;
    public ComboBox<String> cmbPaymentID;

    // Table View and Columns
    public TableView<PaymentDTO> tblPayments;
    public TableColumn<PaymentDTO, String> colPaymentID;
    public TableColumn<PaymentDTO, String> colPaymentType;
    public TableColumn<PaymentDTO, Double> colPayAmount;
    public TableColumn<PaymentDTO, Double> colPaidAmount;
    public TableColumn<PaymentDTO, Double> colPendingAmount;
    public TableColumn<PaymentDTO, LocalDate> colPaymentDate;
    public TableColumn<PaymentDTO, String> colUserID;
    public TableColumn<PaymentDTO, String> colBillID;
    public TableColumn<PaymentDTO, String> colPurchaseID;

    private final PaymentBO paymentBO = (PaymentBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.PAYMENT);

    public void btnAddPaymentDetails(ActionEvent actionEvent) {
        if (!isPaymentValid()) return;
        try {
            PaymentDTO payment = createPaymentObject();
            boolean saved = paymentBO.savePayment(payment);

            if (saved) {
                new Alert(Alert.AlertType.INFORMATION, "Payment Added Successfully!").show();
                loadIDs();
                loadPaymentTable();
                clearFields();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to Add Payment").show();
            }

        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Error: " + e.getMessage()).show();
            e.printStackTrace();
        }
    }

    public void btnSearchPaymentDetails(ActionEvent actionEvent) {
        if (cmbPaymentID.getValue() == null || cmbPaymentID.getValue().isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please select a Payment ID").show();
            return;
        }

        try {
            PaymentDTO p = paymentBO.searchPayment(cmbPaymentID.getValue());

            if (p == null) {
                new Alert(Alert.AlertType.WARNING, "Payment Not Found").show();
                return;
            }

            cmbPaymentType.setValue(p.getPaymentType());
            txtPaymentAmount.setText(String.valueOf(p.getPayAmount()));
            txtPaidAmount.setText(String.valueOf(p.getPaidAmount()));
            txtPendings.setText(String.valueOf(p.getPendingAmount()));
            dtpPaymentDate.setValue(p.getPaymentDate());
            cmbUserID.setValue(p.getUserID());
            cmbBillID.setValue(p.getBillID());
            cmbPurchaseID.setValue(p.getPurchaseID());

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database Error: " + e.getMessage()).show();
            e.printStackTrace();
        }
    }

    public void btnUpdatePaymentDetails(ActionEvent actionEvent) {
        if (!isPaymentValid()) return;
        try {
            PaymentDTO payment = createPaymentObject();
            boolean updated = paymentBO.updatePayment(payment);

            if (updated) {
                new Alert(Alert.AlertType.INFORMATION, "Payment Updated Successfully!").show();
                loadIDs();
                loadPaymentTable();
                clearFields();
            } else {
                new Alert(Alert.AlertType.ERROR, "Update Failed").show();
            }

        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Error: " + e.getMessage()).show();
            e.printStackTrace();
        }
    }

    public void btnDeletePaymentDetails(ActionEvent actionEvent) {
        if (cmbPaymentID.getValue() == null || cmbPaymentID.getValue().isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please select a Payment ID to delete").show();
            return;
        }

        try {
            Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION,
                    "Are you sure you want to delete this payment?",
                    ButtonType.YES, ButtonType.NO);
            confirmAlert.showAndWait();

            if (confirmAlert.getResult() == ButtonType.YES) {
                boolean deleted = paymentBO.deletePayment(cmbPaymentID.getValue());

                if (deleted) {
                    new Alert(Alert.AlertType.INFORMATION, "Payment Deleted Successfully!").show();
                    loadIDs();
                    loadPaymentTable();
                    clearFields();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Delete Failed").show();
                }
            }

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database Error: " + e.getMessage()).show();
            e.printStackTrace();
        }
    }

    public void btnClearFields(ActionEvent actionEvent) {
        clearFields();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // Initialize table columns
        colPaymentID.setCellValueFactory(new PropertyValueFactory<>("paymentID"));
        colPaymentType.setCellValueFactory(new PropertyValueFactory<>("paymentType"));
        colPayAmount.setCellValueFactory(new PropertyValueFactory<>("payAmount"));
        colPaidAmount.setCellValueFactory(new PropertyValueFactory<>("paidAmount"));
        colPendingAmount.setCellValueFactory(new PropertyValueFactory<>("pendingAmount"));
        colPaymentDate.setCellValueFactory(new PropertyValueFactory<>("paymentDate"));
        colUserID.setCellValueFactory(new PropertyValueFactory<>("userID"));
        colBillID.setCellValueFactory(new PropertyValueFactory<>("billID"));
        colPurchaseID.setCellValueFactory(new PropertyValueFactory<>("purchaseID"));

        // Set table row click event
        tblPayments.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                loadPaymentDataToFields(newSelection);
            }
        });

        try {
            loadIDs();
            loadPaymentTable();
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Initialization Error: " + e.getMessage()).show();
            e.printStackTrace();
        }

        cmbPaymentType.getItems().addAll(
                "Supplier Payment",
                "Bill Payment",
                "Expenses Payment"
        );

        // Auto-calculate pending amount when amounts change
        txtPaymentAmount.textProperty().addListener((obs, old, newVal) -> calculatePending());
        txtPaidAmount.textProperty().addListener((obs, old, newVal) -> calculatePending());
    }

    private void calculatePending() {
        try {
            if (!txtPaymentAmount.getText().isEmpty() && !txtPaidAmount.getText().isEmpty()) {
                double total = Double.parseDouble(txtPaymentAmount.getText());
                double paid = Double.parseDouble(txtPaidAmount.getText());
                double pending = total - paid;
                txtPendings.setText(String.format("%.2f", pending));
            }
        } catch (NumberFormatException e) {
            // Ignore if invalid number
        }
    }

    private void loadPaymentDataToFields(PaymentDTO payment) {
        cmbPaymentID.setValue(payment.getPaymentID());
        cmbPaymentType.setValue(payment.getPaymentType());
        txtPaymentAmount.setText(String.valueOf(payment.getPayAmount()));
        txtPaidAmount.setText(String.valueOf(payment.getPaidAmount()));
        txtPendings.setText(String.valueOf(payment.getPendingAmount()));
        dtpPaymentDate.setValue(payment.getPaymentDate());
        cmbUserID.setValue(payment.getUserID());
        cmbBillID.setValue(payment.getBillID());
        cmbPurchaseID.setValue(payment.getPurchaseID());
    }

    private boolean isPaymentValid() {
        if (cmbPaymentType.getValue() == null || cmbPaymentID.getValue() == null) {
            new Alert(Alert.AlertType.ERROR, "Please select a payment type and payment ID!").show();
            return false;
        }

        if (txtPaymentAmount.getText().isEmpty() || txtPaidAmount.getText().isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Please enter payment amount and paid amount!").show();
            return false;
        }

        try {
            double total = Double.parseDouble(txtPaymentAmount.getText());
            double paid = Double.parseDouble(txtPaidAmount.getText());

            if (total <= 0 || paid < 0) {
                new Alert(Alert.AlertType.ERROR, "Please enter valid amounts!").show();
                return false;
            }

            if (paid > total) {
                new Alert(Alert.AlertType.ERROR, "Paid amount cannot exceed total amount!").show();
                return false;
            }
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Please enter valid numbers for amounts!").show();
            return false;
        }

        if (dtpPaymentDate.getValue() == null) {
            new Alert(Alert.AlertType.ERROR, "Please select payment date!").show();
            return false;
        }

        if (cmbUserID.getValue() == null) {
            new Alert(Alert.AlertType.ERROR, "Please select user ID!").show();
            return false;
        }

        // At least one reference ID should be selected based on payment type
        String paymentType = cmbPaymentType.getValue();
        if (paymentType.equals("Supplier Payment") && cmbPurchaseID.getValue() == null) {
            new Alert(Alert.AlertType.ERROR, "Please select Purchase ID for Supplier Payment!").show();
            return false;
        }
        if (paymentType.equals("Bill Payment") && cmbBillID.getValue() == null) {
            new Alert(Alert.AlertType.ERROR, "Please select Bill ID for Bill Payment!").show();
            return false;
        }

        return true;
    }

    private void generatePaymentID() throws SQLException {
        cmbPaymentID.setValue(paymentBO.generateNextPaymentID());
    }

    private void loadIDs() throws SQLException {
        List<String> listPaymentID = paymentBO.getAllPaymentIDs();
        ObservableList<String> paymentIDList = FXCollections.observableArrayList(listPaymentID);
        cmbPaymentID.setItems(paymentIDList);

        List<String> listPurchaseID = paymentBO.getAllPurchaseIDs();
        ObservableList<String> purchaseIDList = FXCollections.observableArrayList(listPurchaseID);
        cmbPurchaseID.setItems(purchaseIDList);

        List<String> listBillID = paymentBO.getAllBillIDs();
        ObservableList<String> billIDList = FXCollections.observableArrayList(listBillID);
        cmbBillID.setItems(billIDList);

        List<String> listUserID = paymentBO.getAllUserIDs();
        ObservableList<String> userIDList = FXCollections.observableArrayList(listUserID);
        cmbUserID.setItems(userIDList);

        generatePaymentID();
    }

    private void loadPaymentTable() throws SQLException {
        List<PaymentDTO> payments = paymentBO.getAllPayments();
        ObservableList<PaymentDTO> paymentList = FXCollections.observableArrayList(payments);
        tblPayments.setItems(paymentList);
    }

    private void clearFields() {
        txtPaymentAmount.clear();
        txtPaidAmount.clear();
        txtPendings.clear();
        cmbPaymentType.setValue(null);
        cmbUserID.setValue(null);
        cmbBillID.setValue(null);
        cmbPurchaseID.setValue(null);
        dtpPaymentDate.setValue(null);
        tblPayments.getSelectionModel().clearSelection();

        try {
            generatePaymentID();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private PaymentDTO createPaymentObject() {
        String id = cmbPaymentID.getValue();
        String type = cmbPaymentType.getValue();
        double total = Double.parseDouble(txtPaymentAmount.getText());
        double paid = Double.parseDouble(txtPaidAmount.getText());
        double pending = total - paid;
        LocalDate date = dtpPaymentDate.getValue();
        String user = cmbUserID.getValue();

        String bill = null;
        String purchase = null;

        if (type.equals("Supplier Payment") && cmbPurchaseID.getValue() != null) {
            purchase = cmbPurchaseID.getValue();
        }
        if (type.equals("Bill Payment") && cmbBillID.getValue() != null) {
            bill = cmbBillID.getValue();
        }

        return new PaymentDTO(id, type, total, paid, pending, date, user, bill, purchase);
    }
}