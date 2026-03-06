package lk.ijse.hnhhigland.dao.custom;

import lk.ijse.hnhhigland.entity.Category;

import java.sql.SQLException;

public interface CategoryDAO extends  CrudDAO<Category>{
    String getCategoryName(String categoryID) throws SQLException;
}
