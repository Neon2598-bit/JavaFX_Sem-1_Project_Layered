package lk.ijse.hnhhigland.dao.custom.impl;

import lk.ijse.hnhhigland.dao.custom.CategoryDAO;
import lk.ijse.hnhhigland.dto.CategoryDTO;
import lk.ijse.hnhhigland.entity.Category;
import lk.ijse.hnhhigland.utill.CRUDUtill;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoryDAOImpl implements CategoryDAO {

    @Override
    public boolean save(Category category) throws SQLException {
        String sql = "INSERT INTO Category VALUES (?, ?)";
        return CRUDUtill.execute(sql, category.getCategoryID(), category.getCategoryName());
    }

    @Override
    public boolean isExist(String categoryID) throws SQLException {
        String sql = "SELECT category_id FROM Category WHERE category_id = ?";
        ResultSet rs = CRUDUtill.execute(sql, categoryID);
        return rs.next();
    }

    @Override
    public String getCategoryName(String categoryID) throws SQLException {
        String sql = "SELECT category_name FROM Category WHERE category_id = ?";
        ResultSet rs = CRUDUtill.execute(sql, categoryID);

        if (rs.next()) {
            return rs.getString("category_name");
        }
        return null;
    }

    @Override
    public String generateNextID() throws SQLException {
        String sql = "SELECT category_id FROM Category ORDER BY category_id DESC LIMIT 1";
        ResultSet rs = CRUDUtill.execute(sql);

        if (rs.next()) {
            String lastID = rs.getString("category_id");
            String prefix = lastID.replaceAll("[0-9]", "");
            int number = Integer.parseInt(lastID.replaceAll("[^0-9]", ""));
            number++;
            return prefix + String.format("%03d", number);
        } else {
            return "CAT001";
        }
    }

    @Override
    public List<String> getAllIDs() throws SQLException {
        String sql = "SELECT category_id FROM Category ORDER BY category_id";
        ResultSet rs = CRUDUtill.execute(sql);

        List<String> categoryIds = new ArrayList<>();
        while (rs.next()) {
            categoryIds.add(rs.getString("category_id"));
        }
        return categoryIds;
    }

    @Override
    public List<Category> getAll() throws SQLException {
        String sql = "SELECT * FROM Category ORDER BY category_id";
        ResultSet rs = CRUDUtill.execute(sql);

        List<Category> categories = new ArrayList<>();
        while (rs.next()) {
            categories.add(new Category(
                    rs.getString("category_id"),
                    rs.getString("category_name")
            ));
        }
        return categories;
    }

    @Override
    public Category search(String categoryID) throws SQLException {
        String sql = "SELECT * FROM Category WHERE category_id = ?";
        ResultSet rs = CRUDUtill.execute(sql, categoryID);

        if (rs.next()) {
            return new Category(
                    rs.getString("category_id"),
                    rs.getString("category_name")
            );
        }
        return null;
    }

    @Override
    public boolean update(Category category) throws SQLException {
        String sql = "UPDATE Category SET category_name = ? WHERE category_id = ?";
        return CRUDUtill.execute(sql, category.getCategoryName(), category.getCategoryID());
    }

    @Override
    public boolean delete(String categoryID) throws SQLException {
        String sql = "DELETE FROM Category WHERE category_id = ?";
        return CRUDUtill.execute(sql, categoryID);
    }

    @Override
    public boolean isInUse(String categoryID) throws SQLException {
        String sql = "SELECT COUNT(*) as count FROM Product WHERE item_category = ?";
        ResultSet rs = CRUDUtill.execute(sql, categoryID);

        if (rs.next()) {
            return rs.getInt("count") > 0;
        }
        return false;
    }

    @Override
    public Category search(String ID, String id) throws SQLException {
        return null;
    }

    @Override
    public boolean delete(String ID, String id) throws SQLException {
        return false;
    }
}