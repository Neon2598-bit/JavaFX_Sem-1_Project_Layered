package lk.ijse.hnhhigland.dao.custom.impl;

import lk.ijse.hnhhigland.dao.custom.InventoryDAO;
import lk.ijse.hnhhigland.entity.Product;
import lk.ijse.hnhhigland.utill.CRUDUtill;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InventoryDAOImpl implements InventoryDAO {

    @Override
    public boolean save (Product product) throws SQLException {
        String sql = "INSERT INTO Product VALUES (?,?,?,?,?,?,?)";

        return CRUDUtill.execute(sql,
                product.getProductID(),
                product.getProductName(),
                product.getProductUnitPrice(),
                product.getProductCostPrice(),
                product.getProductCategoryID(),
                product.getProductQuantity(),
                product.getProductReOrderLevel()
        );
    }

    @Override
    public List<Product> getAll() throws SQLException {
        return List.of();
    }

    @Override
    public Product search (String productID) throws SQLException {
        String sql = "SELECT * FROM Product WHERE item_id=?";

        ResultSet resultSet = CRUDUtill.execute(sql, productID);

        if (resultSet.next()) {
            return new Product(
                    resultSet.getString("item_id"),
                    resultSet.getString("item_name"),
                    resultSet.getDouble("item_unit_price"),
                    resultSet.getDouble("item_cost_price"),
                    resultSet.getString("item_category"),
                    resultSet.getInt("qty"),
                    resultSet.getInt("re_order_level")
            );
        }
        return null;
    }

    @Override
    public boolean update (Product product) throws SQLException {
        String sql = "UPDATE Product SET item_name = ?, item_unit_price = ?, item_cost_price = ?, item_category = ?, qty = ?, re_order_level = ? WHERE item_id = ?";

        return CRUDUtill.execute(sql,
                product.getProductName(),
                product.getProductUnitPrice(),
                product.getProductCostPrice(),
                product.getProductCategoryID(),
                product.getProductQuantity(),
                product.getProductReOrderLevel(),
                product.getProductID()
        );
    }

    @Override
    public boolean delete (String id) throws SQLException {
        String sql = "DELETE FROM Product WHERE item_id=?";
        return CRUDUtill.execute(sql, id);
    }

    @Override
    public List<String> getAllIDs() throws SQLException {
        String sql = "SELECT item_id FROM Product";
        ResultSet rs = CRUDUtill.execute(sql);

        List<String> itemIds = new ArrayList<>();
        while (rs.next()) {
            itemIds.add(rs.getString("item_id"));
        }
        return itemIds;
    }

    @Override
    public List <String> getCategoryIDs() throws SQLException {
        String sql = "SELECT category_id FROM Category";
        ResultSet rs = CRUDUtill.execute(sql);

        List<String> categoryIds = new ArrayList<>();
        while (rs.next()) {
            categoryIds.add(rs.getString("category_id"));
        }
        return categoryIds;
    }

    @Override
    public List<Product> getLowStockProducts() throws SQLException {
        String sql = "SELECT * FROM Product WHERE qty <= re_order_level";
        ResultSet rs = CRUDUtill.execute(sql);

        List<Product> lowStockProducts = new ArrayList<>();
        while (rs.next()) {
            lowStockProducts.add(new Product(
                    rs.getString("item_id"),
                    rs.getString("item_name"),
                    rs.getDouble("item_unit_price"),
                    rs.getDouble("item_cost_price"),
                    rs.getString("item_category"),
                    rs.getInt("qty"),
                    rs.getInt("re_order_level")
            ));
        }
        return lowStockProducts;
    }

    @Override
    public  boolean updateStock(String itemId, int quantity) throws SQLException {
        String sql = "UPDATE Product SET qty = qty - ? WHERE item_id = ?";
        return CRUDUtill.execute(sql, quantity, itemId);
    }

    @Override
    public  boolean increaseStock(String itemId, int quantity) throws SQLException {
        String sql = "UPDATE Product SET qty = qty + ? WHERE item_id = ?";
        return CRUDUtill.execute(sql, quantity, itemId);
    }

    @Override
    public  String generateNextID() throws SQLException {
        String sql = "SELECT item_id FROM Product ORDER BY item_id DESC LIMIT 1";
        ResultSet rs = CRUDUtill.execute(sql);

        if (rs.next()) {
            String lastID = rs.getString("item_id");

            String prefix = lastID.replaceAll("[0-9]","");
            int number = Integer.parseInt (lastID.replaceAll ("[^0-9]",""));
            number++;

            return prefix + String.format("%03d", number);
        } else {
            return "PRO001";
        }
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
    public Product search(String ID, String id) throws SQLException {
        return null;
    }

    @Override
    public boolean delete(String ID, String id) throws SQLException {
        return false;
    }

    @Override
    public  List<String> getAllProductNames() throws SQLException {
        String sql = "SELECT item_name FROM Product ORDER BY item_name";
        ResultSet rs = CRUDUtill.execute(sql);

        List<String> names = new ArrayList<>();
        while (rs.next()) {
            names.add(rs.getString("item_name"));
        }
        return names;
    }

    @Override
    public Product searchProductByName(String itemName) throws SQLException {
        String sql = "SELECT * FROM Product WHERE item_name = ?";
        ResultSet rs = CRUDUtill.execute(sql, itemName);

        System.out.println ("Searching for product by name " + itemName);

        if (rs.next()) {
            System.out.println ("Data Found..."+itemName);
            return new Product(
                    rs.getString("item_id"),
                    rs.getString("item_name"),
                    rs.getDouble("item_unit_price"),
                    rs.getDouble("item_cost_price"),
                    rs.getString("item_category"),
                    rs.getInt("qty"),
                    rs.getInt("re_order_level")
            );
        }
        System.out.println ("Data Not Found..."+itemName);
        return null;
    }
}
