package lk.ijse.hnhhigland.bo.custom.impl;

import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import lk.ijse.hnhhigland.bo.custom.PlaceOrderBO;
import lk.ijse.hnhhigland.dao.custom.*;
import lk.ijse.hnhhigland.db.DBConnection;
import lk.ijse.hnhhigland.dto.BillDTO;
import lk.ijse.hnhhigland.dto.ProductDTO;
import lk.ijse.hnhhigland.dto.SaleItemDTO;
import lk.ijse.hnhhigland.entity.Bill;
import lk.ijse.hnhhigland.entity.Product;
import lk.ijse.hnhhigland.entity.Sale_item;
import lk.ijse.hnhhigland.view.tdm.BillItemTM;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.view.JasperViewer;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;

public class PlaceOrderBOImpl implements PlaceOrderBO {

    private final BillDAO  billDAO = (BillDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.BILL);
    private final BillItemDAO saleDAO = (BillItemDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.BILL_ITEM);
    private final UserDAO userDAO = (UserDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.USER);
    private final CustomerDAO customerDAO = (CustomerDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.CUSTOMER);
    private final InventoryDAO inventoryDAO = (InventoryDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.INVENTORY);

    @Override
    public boolean saveBill(BillDTO bill) throws SQLException {
        return billDAO.save(new Bill(bill.getBillID(),bill.getBillDate(),bill.getCustomerID(),bill.getUserID()));
    }

    @Override
    public boolean updateBill(BillDTO bill) throws SQLException {
        return billDAO.update(new Bill(bill.getBillID(),bill.getBillDate(),bill.getCustomerID(),bill.getUserID()));
    }

    @Override
    public boolean deleteBill(String billId) throws SQLException {
        return billDAO.delete(billId);
    }

    @Override
    public String generateNextBillID() throws SQLException {
        return billDAO.generateNextID();
    }

    @Override
    public List<String> getAllBillIDs() throws SQLException {
        return billDAO.getAllIDs();
    }

    @Override
    public boolean searchSaleItem(String billId) throws SQLException {
        return saleDAO.searchBillItem(billId);
    }

    @Override
    public boolean saveSaleItem(SaleItemDTO saleItem) throws SQLException {
        return saleDAO.save(new Sale_item(saleItem.getBillID(),saleItem.getItemID(),saleItem.getItemQuantity(),
                saleItem.getSubTotal(),saleItem.getCostPrice(),saleItem.getDiscount(),saleItem.getTotalAmount()));
    }

    @Override
    public void printBillPDF(String billId) throws SQLException, JRException {
        Connection connection = DBConnection.getInstance().getConnection();
        InputStream resourceAsStream = getClass().getResourceAsStream("/jasper/Bill.jrxml");
        JasperReport jasperReport = JasperCompileManager.compileReport(resourceAsStream);
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put("BILL_ID", billId);

        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, connection);
        JasperViewer.viewReport(jasperPrint, false);
    }

    @Override
    public List<String> getAllProductNames() throws SQLException {
        return inventoryDAO.getAllProductNames();
    }

    @Override
    public ProductDTO searchProductByName(String itemName) throws SQLException {
        System.out.println ("Searching for product by name..."+itemName);
        Product product = inventoryDAO.searchProductByName(itemName);
        if (product == null){
            return null;
        }
        return new ProductDTO(product.getProductID(), product.getProductName(), product.getProductUnitPrice(), product.getProductCostPrice(), product.getProductCategoryID(), product.getProductQuantity(), product.getProductReOrderLevel());
    }

    @Override
    public boolean updateProductStock(String itemId, int quantity) throws SQLException {
        return inventoryDAO.updateStock(itemId, quantity);
    }

    @Override
    public ProductDTO searchProduct(String ID) throws SQLException {
        Product product = inventoryDAO.search(ID);
        return new ProductDTO(product.getProductCategoryID(), product.getProductName(), product.getProductUnitPrice(), product.getProductCostPrice(), product.getProductQuantity(), product.getProductReOrderLevel());
    }

    @Override
    public void saveReceipt(String billID, ObservableList<BillItemTM> billItems) {
        System.out.println("Saving receipt for "+billID);
        Connection connection = null;
        try {
            connection = DBConnection.getInstance().getConnection();
            connection.setAutoCommit(false); // START TRANSACTION

            double grandTotal = calculateGrandTotal(billItems);

            for (BillItemTM item : billItems) {
                SaleItemDTO saleItem = new SaleItemDTO(
                        billID,
                        item.getItemId(),
                        item.getQuantity(),
                        item.getSubTotal(),
                        item.getUnitPrice(),
                        item.getDiscount(),
                        grandTotal
                );

                boolean isSaved = saveSaleItem(saleItem);

                if (!isSaved) {
                    throw new SQLException("Failed to save bill item: " + item.getItemId());
                }

                boolean isStockUpdated = updateProductStock(item.getItemId(), item.getQuantity());

                if (!isStockUpdated) {
                    throw new SQLException("Failed to update stock for item: " + item.getItemId());
                }
            }

            connection.commit();

            new Alert(Alert.AlertType.INFORMATION,
                    "Bill saved successfully!\nTotal: Rs. " + String.format("%.2f", grandTotal)).show();

        } catch (SQLException e) {
            if (connection != null) {
                try {
                    connection.rollback();
                    new Alert(Alert.AlertType.ERROR,
                            "Failed to save bill. All changes have been rolled back.\nError: " + e.getMessage()).show();
                } catch (SQLException rollbackEx) {
                    new Alert(Alert.AlertType.ERROR,
                            "Failed to rollback transaction: " + rollbackEx.getMessage()).show();
                }
            }
        } finally {
            if (connection != null) {
                try {
                    connection.setAutoCommit(true);
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    @Override
    public double calculateGrandTotal(ObservableList<BillItemTM> billItems) {
        double total = 0.0;
        for (BillItemTM item : billItems) {
            total += item.getSubTotal();
        }
        return total;
    }

    @Override
    public List<String> getAllUserIDs() throws SQLException {
        return userDAO.getAllIDs();
    }

    @Override
    public List<String> getAllCustomerIDs() throws SQLException {
        List<String> stringList = customerDAO.getAllIDs();
        return stringList;
    }
}
