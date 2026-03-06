package lk.ijse.hnhhigland.bo.custom;

import lk.ijse.hnhhigland.dto.CategoryDTO;
import lk.ijse.hnhhigland.dto.ProductDTO;
import lk.ijse.hnhhigland.view.tdm.ProductTM;

import java.sql.SQLException;
import java.util.List;

public interface InventoryBO extends SuperBO{

    //Product
    boolean saveProduct (ProductDTO product) throws SQLException;
    boolean updateProduct (ProductDTO product) throws SQLException;
    ProductDTO searchProduct(String ID) throws SQLException;
    boolean deleteProduct(String ID) throws SQLException;
    List<String> getAllProductIDs() throws SQLException;
    List<ProductDTO> getLowStockProducts() throws SQLException;
    List <String> getProductCategoryIDs() throws SQLException;
    String generateNextProductID() throws SQLException;

    // Category
    boolean saveCategory(CategoryDTO categoryDTO) throws SQLException;
    boolean isExistCategory(String categoryID) throws SQLException;
    String getCategoryName(String categoryID) throws SQLException;
    String generateNextCategoryID() throws SQLException;
    List<String> getAllCategoryIDs() throws SQLException;
    List<CategoryDTO> getAllCategories() throws SQLException;
    CategoryDTO searchCategory(String categoryID) throws SQLException;
    boolean updateCategory(CategoryDTO categoryDTO) throws SQLException;
    boolean deleteCategory(String categoryID) throws SQLException;
    boolean isInUseCategory(String categoryID) throws SQLException;

    //Product Join Query
    List<ProductTM> getAllProducts() throws SQLException;
}
