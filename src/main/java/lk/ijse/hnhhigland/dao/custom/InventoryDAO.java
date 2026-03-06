package lk.ijse.hnhhigland.dao.custom;

import lk.ijse.hnhhigland.entity.Product;

import java.sql.SQLException;
import java.util.List;

public interface InventoryDAO extends CrudDAO<Product> {
    List<Product> getLowStockProducts() throws SQLException;
    boolean updateStock(String itemId, int quantity) throws SQLException;
    boolean increaseStock(String itemId, int quantity) throws SQLException;
    List<String> getAllProductNames() throws SQLException;
    Product searchProductByName(String itemName) throws SQLException;
    List <String> getCategoryIDs() throws SQLException;
}
