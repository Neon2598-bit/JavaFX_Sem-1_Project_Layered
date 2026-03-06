package lk.ijse.hnhhigland.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.hnhhigland.bo.custom.BOFactory;
import lk.ijse.hnhhigland.bo.custom.ExpenseBO;
import lk.ijse.hnhhigland.bo.custom.impl.ExpenseBOImpl;
import lk.ijse.hnhhigland.dto.ExpenseDTO;
import lk.ijse.hnhhigland.enums.ExpenseType;

import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;

public class ExpensesPageFormController implements Initializable {
    public TextField txtExpensesAmount;
    public TextField txtDescription;
    public ComboBox txtUserID;
    public TableView tblExpense;
    public TableColumn colExpenseID;
    public TableColumn colPaymentID;
    public TableColumn colUserID;
    public TableColumn colExpenseType;
    public TableColumn colDescription;
    public TableColumn colAmount;
    public DatePicker dtpExpenseDate;
    public ComboBox cmbExpenseID;
    public ComboBox cmbPaymentID;
    public ComboBox cmbExpenseType;

    private final ExpenseBO expenseBO = (ExpenseBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.EXPENSE);

    public void btnAddExpense(ActionEvent actionEvent) {
        if (!validInputs()) return;
        ExpenseDTO expense = new ExpenseDTO(
                cmbExpenseID.getValue().toString(),
                cmbPaymentID.getValue().toString(),
                cmbExpenseType.getValue().toString(),
                Double.parseDouble(txtExpensesAmount.getText()),
                dtpExpenseDate.getValue(),
                txtDescription.getText(),
                txtUserID.getValue().toString()
        );

        try {
            if (expenseBO.saveExpenses(expense)) {
                new Alert(Alert.AlertType.INFORMATION, "Expense Added").show();
                loadAll();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to Add Expense").show();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    public void btnSearchexpense(ActionEvent actionEvent) {
        try {
            ExpenseDTO expense = expenseBO.searchExpenses(cmbExpenseID.getValue().toString());

            if (expense != null) {
                cmbPaymentID.setValue(expense.getPaymentID());
                cmbExpenseType.setValue(expense.getExpenseType());
                txtExpensesAmount.setText(String.valueOf(expense.getAmount()));
                dtpExpenseDate.setValue(expense.getExpenseDate());
                txtDescription.setText(expense.getDescription());
                txtUserID.setValue(expense.getUserID());
            } else {
                new Alert(Alert.AlertType.ERROR, "Expense Not Found").show();
            }
        } catch (Exception ignored) {
            new Alert(Alert.AlertType.ERROR, "Database Error"+ignored.getMessage()).show();
        }
    }

    public void btnUpdateExpense(ActionEvent actionEvent) {
        if (!validInputs()) return;
        ExpenseDTO expense = new ExpenseDTO(
                cmbExpenseID.getValue().toString(),
                cmbPaymentID.getValue().toString(),
                cmbExpenseType.getValue().toString(),
                Double.parseDouble(txtExpensesAmount.getText()),
                dtpExpenseDate.getValue(),
                txtDescription.getText(),
                txtUserID.getValue().toString()
        );

        try {
            boolean updated = expenseBO.updateExpenses(expense);

            if (updated) {
                new Alert(Alert.AlertType.INFORMATION, "Expense Updated").show();
                loadAll();
            } else {
                new Alert(Alert.AlertType.ERROR, "Expense Not Found").show();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    public void btnDeleteExpense(ActionEvent actionEvent) {
        try {
            boolean deleted = expenseBO.deleteExpenses(cmbExpenseID.getValue().toString());
            if (deleted) {
                new Alert(Alert.AlertType.INFORMATION, "Expense Deleted").show();
                loadAll();
            } else {
                new Alert(Alert.AlertType.ERROR, "Expense Not Found").show();
            }
        } catch (Exception ignored) {
            new Alert(Alert.AlertType.ERROR, "Database Error"+ignored.getMessage()).show();
        }
    }

    public void btnClearFields(ActionEvent actionEvent) {
        cmbPaymentID.setValue(null);
        cmbExpenseType.setValue(null);
        txtExpensesAmount.clear();
        txtDescription.clear();
        txtUserID.setValue(null);
        dtpExpenseDate.setValue(null);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colExpenseID.setCellValueFactory(new PropertyValueFactory<>("expenseID"));
        colPaymentID.setCellValueFactory(new PropertyValueFactory<>("paymentID"));
        colUserID.setCellValueFactory(new PropertyValueFactory<>("userID"));
        colExpenseType.setCellValueFactory(new PropertyValueFactory<>("expenseType"));
        colDescription.setCellValueFactory(new PropertyValueFactory<>("description"));
        colAmount.setCellValueFactory(new PropertyValueFactory<>("amount"));

        try {
            loadAll();
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private boolean validInputs () {
        if (cmbExpenseID.getValue() == null || cmbPaymentID.getValue() == null || cmbExpenseType.getValue() == null || txtExpensesAmount.getText().isEmpty() || txtUserID.getValue() == null) {
            new Alert(Alert.AlertType.ERROR, "All fields are required fill").show();
            return false;
        }

        return true;
    }

    private void loadTable() throws SQLException {
            ObservableList<ExpenseDTO> list =
                    FXCollections.observableArrayList(expenseBO.getAllExpenses());
            tblExpense.setItems(list);
    }

    private void loadUserIDs() throws SQLException {

        List <String> userIDs = expenseBO.getAllUserIDs();
        ObservableList <String> userList = FXCollections.observableArrayList(userIDs);
        txtUserID.setItems(userList);

        List <String> paymentIDs = expenseBO.getAllPaymentIDs();
        ObservableList <String> paymentList = FXCollections.observableArrayList(paymentIDs);
        cmbPaymentID.setItems(paymentList);

        List <String> expenseIDs = expenseBO.getAllExpensesIDs();
        ObservableList <String> expenseList = FXCollections.observableArrayList(expenseIDs);
        cmbExpenseID.setItems(expenseList);
    }

    private void generateExpenseID () throws SQLException {
        cmbExpenseID.setValue(expenseBO.generateNextExpenseID());
    }

    private void loadExpenseType () {
        cmbExpenseType.getItems().addAll(ExpenseType.getExpenseTypes());
    }

    private void loadAll () throws SQLException {
        generateExpenseID();
        loadExpenseType();
        loadUserIDs();
        loadTable();
    }


}
