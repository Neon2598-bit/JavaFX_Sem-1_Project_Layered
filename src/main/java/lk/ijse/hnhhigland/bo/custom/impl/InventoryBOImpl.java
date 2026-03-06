package lk.ijse.hnhhigland.bo.custom.impl;

import lk.ijse.hnhhigland.bo.custom.InventoryBO;
import lk.ijse.hnhhigland.dao.custom.CategoryDAO;
import lk.ijse.hnhhigland.dao.custom.DAOFactory;
import lk.ijse.hnhhigland.dao.custom.InventoryDAO;
import lk.ijse.hnhhigland.dao.custom.QueryDAO;
import lk.ijse.hnhhigland.dto.CategoryDTO;
import lk.ijse.hnhhigland.dto.ProductDTO;
import lk.ijse.hnhhigland.entity.Category;
import lk.ijse.hnhhigland.entity.Product;
import lk.ijse.hnhhigland.view.tdm.ProductTM;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InventoryBOImpl implements InventoryBO {

    private final InventoryDAO inventoryDAO = (InventoryDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.INVENTORY);
    private final CategoryDAO  categoryDAO = (CategoryDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.CATEGORY);
    private final QueryDAO queryDAO = (QueryDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.QUERY);


    @Override
    public boolean saveProduct(ProductDTO product) throws SQLException {
        return inventoryDAO.save(new Product(product.getItemID(), product.getItemName(), product.getItemUnitPrice(), product.getItemCostPrice(), product.getItemCategoryID(), product.getItemQuantity(), product.getReOrderLevel()));
    }

    @Override
    public boolean updateProduct(ProductDTO product) throws SQLException {
        return inventoryDAO.update(new Product(product.getItemName(), product.getItemUnitPrice(), product.getItemCostPrice(), product.getItemCategoryID(), product.getItemQuantity(), product.getReOrderLevel()));
    }

    @Override
    public ProductDTO searchProduct(String ID) throws SQLException {
        Product product = inventoryDAO.search(ID);
        return new ProductDTO(product.getProductCategoryID(), product.getProductName(), product.getProductUnitPrice(), product.getProductCostPrice(), product.getProductQuantity(), product.getProductReOrderLevel());
    }

    @Override
    public boolean deleteProduct(String ID) throws SQLException {
        return inventoryDAO.delete(ID);
    }

    @Override
    public List<String> getAllProductIDs() throws SQLException {
        return inventoryDAO.getAllIDs();
    }

    @Override
    public List<ProductDTO> getLowStockProducts() throws SQLException {
        List<Product> productList = inventoryDAO.getLowStockProducts();
        List<ProductDTO> productDTOList = new ArrayList<>();
        for (Product product : productList) {
            productDTOList.add (new ProductDTO(product.getProductID(), product.getProductName(), product.getProductUnitPrice(), product.getProductCostPrice(), product.getProductCategoryID(), product.getProductQuantity(), product.getProductReOrderLevel()));
        }
        return productDTOList;
    }

    @Override
    public List<String> getProductCategoryIDs() throws SQLException {
        return inventoryDAO.getCategoryIDs();
    }

    @Override
    public String generateNextProductID() throws SQLException {
        return inventoryDAO.generateNextID();
    }

    @Override
    public boolean saveCategory(CategoryDTO categoryDTO) throws SQLException {
        return categoryDAO.save(new Category(categoryDTO.getCategoryID(), categoryDTO.getCategoryName()));
    }

    @Override
    public boolean isExistCategory(String categoryID) throws SQLException {
        return categoryDAO.isExist(categoryID);
    }

    @Override
    public String getCategoryName(String categoryID) throws SQLException {
        return categoryDAO.getCategoryName(categoryID);
    }

    @Override
    public String generateNextCategoryID() throws SQLException {
        return categoryDAO.generateNextID();
    }

    @Override
    public List<String> getAllCategoryIDs() throws SQLException {
        return categoryDAO.getAllIDs();
    }

    @Override
    public List<CategoryDTO> getAllCategories() throws SQLException {
        List<Category> categoryList = categoryDAO.getAll();
        List<CategoryDTO> categoryDTOList = new ArrayList<>();
        for (Category category : categoryList) {
            categoryDTOList.add(new CategoryDTO(category.getCategoryID(), category.getCategoryName()));
        }
        return categoryDTOList;
    }

    @Override
    public CategoryDTO searchCategory(String categoryID) throws SQLException {
        Category category = categoryDAO.search(categoryID);
        return new CategoryDTO(category.getCategoryID(), category.getCategoryName());
    }

    @Override
    public boolean updateCategory(CategoryDTO categoryDTO) throws SQLException {
        return categoryDAO.update(new Category(categoryDTO.getCategoryID(), categoryDTO.getCategoryName()));
    }

    @Override
    public boolean deleteCategory(String categoryID) throws SQLException {
        return categoryDAO.delete(categoryID);
    }

    @Override
    public boolean isInUseCategory(String categoryID) throws SQLException {
        return categoryDAO.isInUse(categoryID);
    }

    @Override
    public List<ProductTM> getAllProducts() throws SQLException {
        return queryDAO.getAll();
    }
}
