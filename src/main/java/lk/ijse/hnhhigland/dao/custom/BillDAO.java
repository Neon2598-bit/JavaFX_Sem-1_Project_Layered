package lk.ijse.hnhhigland.dao.custom;

import lk.ijse.hnhhigland.entity.Bill;

import java.sql.SQLException;

public interface BillDAO extends CrudDAO<Bill>{
    String getUserID (String billID) throws SQLException;
}
