package lk.ijse.hnhhigland.bo.custom.impl;

import lk.ijse.hnhhigland.bo.custom.ExpenseBO;
import lk.ijse.hnhhigland.dao.custom.DAOFactory;
import lk.ijse.hnhhigland.dao.custom.ExpenseDAO;
import lk.ijse.hnhhigland.dao.custom.PaymentDAO;
import lk.ijse.hnhhigland.dao.custom.UserDAO;
import lk.ijse.hnhhigland.dto.ExpenseDTO;
import lk.ijse.hnhhigland.entity.Expense;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ExpenseBOImpl implements ExpenseBO {

    private final ExpenseDAO expenseDAO = (ExpenseDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.EXPENSE);
    private final UserDAO userDAO = (UserDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.USER);
    private final PaymentDAO paymentDAO = (PaymentDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PAYMENT);

    @Override
    public boolean saveExpenses(ExpenseDTO expense) throws SQLException {
        return expenseDAO.save(new Expense(expense.getExpenseID(),expense.getPaymentID(),expense.getExpenseType(),
                expense.getAmount(),expense.getExpenseDate(),expense.getDescription(),expense.getUserID()));
    }

    @Override
    public ExpenseDTO searchExpenses(String expenseID) throws SQLException {
        Expense expense =  expenseDAO.search(expenseID);
        return new ExpenseDTO(expense.getExpenseID(),expense.getPaymentID(),expense.getExpenseType(),
                expense.getAmount(),expense.getExpenseDate(),expense.getDescription(),expense.getUserID());
    }

    @Override
    public boolean updateExpenses(ExpenseDTO expense) throws SQLException {
        return expenseDAO.update(new Expense(expense.getExpenseID(),expense.getPaymentID(),expense.getExpenseType(),
                expense.getAmount(),expense.getExpenseDate(),expense.getDescription(),expense.getUserID()));
    }

    @Override
    public boolean deleteExpenses(String expenseID) throws SQLException {
        return expenseDAO.delete(expenseID);
    }

    @Override
    public List<ExpenseDTO> getAllExpenses() throws SQLException {
        List<Expense> expenseList = expenseDAO.getAll();
        List<ExpenseDTO> expenseDTOList = new ArrayList<>();
        for (Expense expense : expenseList) {
            expenseDTOList.add(new ExpenseDTO(expense.getExpenseID(),expense.getPaymentID(),expense.getExpenseType(),
                    expense.getAmount(),expense.getExpenseDate(),expense.getDescription(),expense.getUserID()));
        }
        return expenseDTOList;
    }

    @Override
    public List<String> getAllExpensesIDs() throws SQLException {
        return expenseDAO.getAllIDs();
    }

    @Override
    public String generateNextExpenseID() throws SQLException {
        return expenseDAO.generateNextID();
    }

    @Override
    public List<String> getAllUserIDs() throws SQLException {
        return userDAO.getAllIDs();
    }

    @Override
    public List<String> getAllPaymentIDs() throws SQLException {
        return paymentDAO.getAllIDs();
    }
}
