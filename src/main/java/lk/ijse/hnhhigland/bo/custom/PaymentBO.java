package lk.ijse.hnhhigland.bo.custom;

import lk.ijse.hnhhigland.dto.PaymentDTO;
import java.sql.SQLException;
import java.util.List;

public interface PaymentBO extends SuperBO{
    boolean savePayment(PaymentDTO payment) throws SQLException;
    PaymentDTO searchPayment(String id) throws SQLException;
    boolean updatePayment(PaymentDTO payment) throws SQLException;
    boolean deletePayment(String id) throws SQLException;
    List<PaymentDTO> getAllPayments() throws SQLException;
    List<String> getAllPaymentIDs() throws SQLException;
    String generateNextPaymentID() throws SQLException;

    //Bill
    List<String> getAllBillIDs() throws SQLException;

    //Purchase
    List<String> getAllPurchaseIDs() throws SQLException;

    //User
    List<String> getAllUserIDs() throws SQLException;
}
