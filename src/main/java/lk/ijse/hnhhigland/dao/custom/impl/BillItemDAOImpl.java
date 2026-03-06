package lk.ijse.hnhhigland.dao.custom.impl;
import lk.ijse.hnhhigland.dao.custom.BillItemDAO;
import lk.ijse.hnhhigland.dto.SaleItemDTO;
import lk.ijse.hnhhigland.entity.Sale_item;
import lk.ijse.hnhhigland.utill.CRUDUtill;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;


public class BillItemDAOImpl implements BillItemDAO {

    @Override
    public boolean save(Sale_item saleItem) throws SQLException {
        String sql = "INSERT INTO Sale_Item (bill_id, item_id, qty, sub_total, cost_price,discount_amount, total_amount) VALUES (?,?,?,?,?,?,?)";

        return CRUDUtill.execute(sql,
                saleItem.getBillID(),
                saleItem.getItemID(),
                saleItem.getItemQuantity(),
                saleItem.getSubTotal(),
                saleItem.getCostPrice(),
                saleItem.getDiscount(),
                saleItem.getTotalAmount()
        );
    }

    @Override
    public List<Sale_item> getAll() throws SQLException {
        return List.of();
    }

    @Override
    public Sale_item search(String id) throws SQLException {
        return null;
    }

    @Override
    public boolean update(Sale_item dto) throws SQLException {
        return false;
    }

    @Override
    public boolean delete(String id) throws SQLException {
        return false;
    }

    @Override
    public List<String> getAllIDs() throws SQLException {
        return List.of();
    }

    @Override
    public String generateNextID() throws SQLException {
        return "";
    }

    @Override
    public boolean isExist(String ID) throws SQLException {
        return false;
    }

    @Override
    public boolean isInUse(String ID) throws SQLException {
        return false;
    }

    @Override
    public Sale_item search(String ID, String id) throws SQLException {
        return null;
    }

    @Override
    public boolean delete(String ID, String id) throws SQLException {
        return false;
    }

    @Override
    public boolean searchBillItem (String billId) throws SQLException {
        String sql = "SELECT * FROM Sale_Item WHERE bill_id=?";
        ResultSet rs = CRUDUtill.execute(sql, billId);

        try {
            return rs.next();
        }finally{
            if (rs != null) rs.close();
        }
    }
}
