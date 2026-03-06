package lk.ijse.hnhhigland.bo.custom;

import lk.ijse.hnhhigland.dto.ExpenseDTO;
import java.sql.SQLException;
import java.util.List;

public interface ExpenseBO extends SuperBO {
    boolean saveExpenses(ExpenseDTO expense) throws SQLException;
    ExpenseDTO searchExpenses(String expenseID) throws SQLException;
    boolean updateExpenses(ExpenseDTO expense) throws SQLException;
    boolean deleteExpenses(String expenseID) throws SQLException;
    List<ExpenseDTO> getAllExpenses() throws SQLException;
    List<String> getAllExpensesIDs() throws SQLException;
    String generateNextExpenseID () throws SQLException;

    //User
    List<String> getAllUserIDs() throws SQLException;

    //Payment
    List<String> getAllPaymentIDs() throws SQLException;
}
