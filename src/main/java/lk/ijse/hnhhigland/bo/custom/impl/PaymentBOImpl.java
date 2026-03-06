package lk.ijse.hnhhigland.bo.custom.impl;

import lk.ijse.hnhhigland.bo.custom.PaymentBO;
import lk.ijse.hnhhigland.dao.custom.*;
import lk.ijse.hnhhigland.dto.PaymentDTO;
import lk.ijse.hnhhigland.entity.Payment;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PaymentBOImpl implements PaymentBO {

    private final PaymentDAO paymentDAO = (PaymentDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PAYMENT);
    private final PurchaseDAO purchaseDAO = (PurchaseDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PURCHASE);
    private final UserDAO userDAO = (UserDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.USER);
    private final BillDAO billDAO = (BillDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.BILL);

    @Override
    public boolean savePayment(PaymentDTO payment) throws SQLException {
        return paymentDAO.save(new Payment(payment.getPaymentID(), payment.getPaymentType(),payment.getPayAmount(),
                payment.getPaidAmount(),payment.getPendingAmount(),payment.getPaymentDate(),payment.getUserID(),
                payment.getBillID(),payment.getPurchaseID()));

    }

    @Override
    public PaymentDTO searchPayment(String id) throws SQLException {
        Payment payment = paymentDAO.search(id);
        return new PaymentDTO(payment.getPaymentID(),payment.getPaymentType(),payment.getTotalPayment(),
                payment.getPaidAmount(),payment.getPendingAmount(),payment.getPaymentDate(),payment.getUserID(),
                payment.getBillID(),payment.getPurchaseID());
    }

    @Override
    public boolean updatePayment(PaymentDTO payment) throws SQLException {
        return paymentDAO.update(new Payment(payment.getPaymentID(),payment.getPaymentType(),payment.getPayAmount(),
                payment.getPaidAmount(),payment.getPendingAmount(),payment.getPaymentDate(),payment.getUserID(),
                payment.getBillID(),payment.getPurchaseID()));
    }

    @Override
    public boolean deletePayment(String id) throws SQLException {
        return paymentDAO.delete(id);
    }

    @Override
    public List<PaymentDTO> getAllPayments() throws SQLException {
        List<Payment> paymentList = paymentDAO.getAll();
        List<PaymentDTO> paymentDTOList = new ArrayList<>();
        for (Payment payment : paymentList) {
            paymentDTOList.add(new PaymentDTO(payment.getPaymentID(),payment.getPaymentType(),payment.getTotalPayment(),
                    payment.getPaidAmount(),payment.getPendingAmount(),payment.getPaymentDate(),payment.getUserID(),
                    payment.getBillID(),payment.getPurchaseID()));
        }
        return paymentDTOList;
    }

    @Override
    public List<String> getAllPaymentIDs() throws SQLException {
        return paymentDAO.getAllIDs();
    }

    @Override
    public String generateNextPaymentID() throws SQLException {
        return paymentDAO.generateNextID();
    }

    @Override
    public List<String> getAllBillIDs() throws SQLException {
        return billDAO.getAllIDs();
    }

    @Override
    public List<String> getAllPurchaseIDs() throws SQLException {
        return purchaseDAO.getAllIDs();
    }

    @Override
    public List<String> getAllUserIDs() throws SQLException {
        return userDAO.getAllIDs();
    }
}
