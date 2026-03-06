package lk.ijse.hnhhigland.dao.custom;

import lk.ijse.hnhhigland.entity.Sale_item;

import java.sql.SQLException;

public interface BillItemDAO extends CrudDAO <Sale_item>{
    boolean searchBillItem (String billId) throws SQLException;
}
