package lk.ijse.hnhhigland.bo.custom.impl;

import javafx.scene.control.Alert;
import lk.ijse.hnhhigland.bo.custom.PurchasesBO;
import lk.ijse.hnhhigland.dao.custom.*;
import lk.ijse.hnhhigland.db.DBConnection;
import lk.ijse.hnhhigland.dto.ProductDTO;
import lk.ijse.hnhhigland.dto.PurchaseDTO;
import lk.ijse.hnhhigland.dto.PurchaseItemDTO;
import lk.ijse.hnhhigland.entity.Product;
import lk.ijse.hnhhigland.entity.Purchase;
import lk.ijse.hnhhigland.entity.Purchase_Item;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PurchasesBOImpl implements PurchasesBO {

    private final PurchaseDAO purchaseDAO = (PurchaseDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PURCHASE);
    private final PurchaseItemDAO purchaseItemDAO = (PurchaseItemDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PURCHASE_ITEM);
    private final InventoryDAO inventoryDAO = (InventoryDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.INVENTORY);
    private final SupplierDAO supplierDAO = (SupplierDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.SUPPLIER);
    private final UserDAO userDAO = (UserDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.USER);

    @Override
    public boolean savePurchases(PurchaseDTO purchase) throws SQLException {
        return purchaseDAO.save(new Purchase(purchase.getPurchaseID(),purchase.getSupplierID(),
                purchase.getPurchaseDate(),purchase.getUserID()));
    }

    @Override
    public List<PurchaseDTO> getAllPurchases() throws SQLException {
        List<Purchase> purchaseList = purchaseDAO.getAll();
        List<PurchaseDTO> purchaseDTOList = new ArrayList<>();
        for (Purchase purchase : purchaseList) {
            purchaseDTOList.add(new PurchaseDTO(purchase.getPurchaseID(),purchase.getSupplierID(),
                    purchase.getPurchaseDate(),purchase.getUserID()));
        }
        return purchaseDTOList;
    }

    @Override
    public PurchaseDTO searchPurchases(String id) throws SQLException {
        Purchase purchase = purchaseDAO.search(id);
        return new PurchaseDTO(purchase.getPurchaseID(),purchase.getSupplierID(),purchase.getPurchaseDate(),
                purchase.getUserID());
    }

    @Override
    public boolean updatePurchases(PurchaseDTO purchase) throws SQLException {
        return purchaseDAO.update(new Purchase(purchase.getPurchaseID(),purchase.getSupplierID(),
                purchase.getPurchaseDate(),purchase.getUserID()));
    }

    @Override
    public boolean deletePurchases(String id) throws SQLException {
        return purchaseDAO.delete(id);
    }

    @Override
    public List<String> getAllPurchaseIDs() throws SQLException {
        return purchaseDAO.getAllIDs();
    }

    @Override
    public String generateNextPurchaseID() throws SQLException {
        return purchaseDAO.generateNextID();
    }

    // Purchase_Item
    @Override
    public List<PurchaseItemDTO> getAllPurchaseItems() throws SQLException {
        List<Purchase_Item> purchaseItemList = purchaseItemDAO.getAll();
        List<PurchaseItemDTO> purchaseItemDTOList = new ArrayList<>();
        for (Purchase_Item purchaseItem : purchaseItemList) {
            purchaseItemDTOList.add(new PurchaseItemDTO(purchaseItem.getPurchaseID(),purchaseItem.getItemID(),
                    purchaseItem.getItemQuantity(),purchaseItem.getUnitPrice(),purchaseItem.getSubTotal()));
        }
        return purchaseItemDTOList;
    }

    @Override
    public PurchaseItemDTO searchPurchaseItem(String purchaseID, String itemID) throws SQLException {
        Purchase_Item purchaseItem = purchaseItemDAO.search(purchaseID,itemID);
        return new PurchaseItemDTO(purchaseItem.getPurchaseID(),purchaseItem.getItemID(),purchaseItem.getItemQuantity(),
                purchaseItem.getUnitPrice(),purchaseItem.getSubTotal());
    }

    @Override
    public boolean savePurchaseItem(PurchaseItemDTO item) throws SQLException {
        return purchaseItemDAO.save(new Purchase_Item(item.getPurchaseID(),item.getItemID(),item.getItemQuantity(),
                item.getUnitPrice(),item.getSubTotal()));
    }

    @Override
    public boolean updatePurchaseItem(PurchaseItemDTO item) throws SQLException {
        return purchaseItemDAO.update(new Purchase_Item(item.getPurchaseID(),item.getItemID(),item.getItemQuantity(),
                item.getUnitPrice(),item.getSubTotal()));
    }

    @Override
    public boolean deletePurchaseItem(String purchaseID, String itemID) throws SQLException {
        return purchaseItemDAO.delete(purchaseID,itemID);
    }

    //Transactions
    @Override
    public void savePurchaseItems (String purchaseID, String itemID, int qty, double unitPrice, double subTotal) throws SQLException {
        Connection connection = null;

        try {
            // Get connection and start transaction
            connection = DBConnection.getInstance().getConnection();
            connection.setAutoCommit(false); // START TRANSACTION

            PurchaseItemDTO item = new PurchaseItemDTO(
                    purchaseID,
                    itemID,
                    qty,
                    unitPrice,
                    subTotal
            );

            // Step 1: Save to Purchase_Item table within transaction
            boolean saved = savePurchaseItem(item);

            if (!saved) {
                throw new SQLException("Failed to save purchase item");
            }

            // Step 2: INCREASE inventory stock within same transaction
            boolean stockIncreased = inventoryDAO.increaseStock(
                    item.getItemID(),
                    item.getItemQuantity()
            );

            if (!stockIncreased) {
                throw new SQLException("Failed to update inventory stock");
            }

            // If both operations succeed, commit the transaction
            connection.commit();
            new Alert(Alert.AlertType.INFORMATION, "Purchase Item Saved & Stock Updated!").show();

        } catch (SQLException e) {
            // If any operation fails, rollback all changes
            if (connection != null) {
                try {
                    connection.rollback();
                    new Alert (Alert.AlertType.ERROR, "Transaction Failed to save purchase item" + e.getMessage()).show();
                } catch (SQLException rollbackEx) {
                    new Alert (Alert.AlertType.ERROR, "Failed to rollback transaction" + rollbackEx.getMessage()).show();
                }
            }
        } catch (NumberFormatException e) {
            new Alert (Alert.AlertType.ERROR, "Please enter valid numbers!" + e.getMessage()).show();
        } finally {
            // Restore auto-commit mode
            if (connection != null) {
                try {
                    connection.setAutoCommit(true);
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void updatePurchaseItem (String purchaseID, String itemID, int newQty, double unitCost) {
        Connection connection = null;

        try {
            connection = DBConnection.getInstance().getConnection();
            connection.setAutoCommit(false);


            // Get old quantity first
            PurchaseItemDTO oldItem = searchPurchaseItem(purchaseID, itemID);
            if (oldItem == null) {
                new Alert(Alert.AlertType.ERROR, "Purchase item not found!").show();
                return;
            }

            int oldQty = oldItem.getItemQuantity();
            int qtyDifference = newQty - oldQty;
            double subTotal = qtyDifference * unitCost;


            PurchaseItemDTO newItem = new PurchaseItemDTO(
                    purchaseID,
                    itemID,
                    newQty,
                    unitCost,
                    subTotal
            );

            // Step 1: Update Purchase_Item
            boolean updated = updatePurchaseItem(newItem);

            if (!updated) {
                throw new SQLException("Failed to update purchase item");
            }

            // Step 2: Adjust inventory based on quantity difference
            boolean stockAdjusted;
            if (qtyDifference > 0) {
                // Quantity increased - add more stock
                stockAdjusted = inventoryDAO.increaseStock(itemID, qtyDifference);
            } else if (qtyDifference < 0) {
                // Quantity decreased - remove stock
                stockAdjusted = inventoryDAO.updateStock(itemID, Math.abs(qtyDifference));
            } else {
                // No quantity change
                stockAdjusted = true;
            }

            if (!stockAdjusted) {
                throw new SQLException("Failed to adjust inventory stock");
            }

            connection.commit();
            new Alert(Alert.AlertType.INFORMATION, "Purchase Item Updated & Stock Adjusted!").show();


        } catch (SQLException e) {
            if (connection != null) {
                try {
                    connection.rollback();
                    new Alert(Alert.AlertType.ERROR, "Update failed. Changes rolled back.\nError: " + e.getMessage()).show();
                } catch (SQLException rollbackEx) {
                    new Alert(Alert.AlertType.ERROR, "Rollback failed: " + rollbackEx.getMessage()).show();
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

    public void deleteItemPurchase (String purchaseID, String itemID) {
        Connection connection = null;

        try {
            connection = DBConnection.getInstance().getConnection();
            connection.setAutoCommit(false);

            // Get item details first to know how much stock to remove
            PurchaseItemDTO item = searchPurchaseItem(purchaseID, itemID);
            if (item == null) {
                new Alert(Alert.AlertType.ERROR, "Purchase item not found!").show();
                return;
            }

            // Step 1: Delete from Purchase_Item
            boolean deleted = deletePurchaseItem(purchaseID, itemID);

            if (!deleted) {
                throw new SQLException("Failed to delete purchase item");
            }

            // Step 2: DECREASE inventory (reverse the purchase)
            boolean stockDecreased = inventoryDAO.updateStock(
                    itemID,
                    item.getItemQuantity()
            );

            if (!stockDecreased) {
                throw new SQLException("Failed to reverse inventory stock");
            }

            connection.commit();
            new Alert(Alert.AlertType.INFORMATION, "Purchase Item Deleted & Stock Adjusted!").show();


        } catch (SQLException e) {
            if (connection != null) {
                try {
                    connection.rollback();
                    new Alert (Alert.AlertType.ERROR, "Transaction failed. Changes rolled back.\nError: " + e.getMessage()).show();
                } catch (SQLException rollbackEx) {
                    new Alert (Alert.AlertType.ERROR, "Rollback failed: " + rollbackEx.getMessage()).show();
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
    public ProductDTO searchProduct(String ID) throws SQLException {
        Product product = inventoryDAO.search(ID);
        return new ProductDTO(product.getProductCategoryID(), product.getProductName(), product.getProductUnitPrice(), product.getProductCostPrice(), product.getProductQuantity(), product.getProductReOrderLevel());
    }

    @Override
    public List<String> getAllProductIDs() throws SQLException {
        return inventoryDAO.getAllIDs();
    }

    @Override
    public List<String> getAllUserIDs() throws SQLException {
        return userDAO.getAllIDs();
    }

    @Override
    public String generateNextUserID() throws SQLException {
        return userDAO.generateNextID();
    }

    @Override
    public List<String> getAllSupplierIDs() throws SQLException {
        return supplierDAO.getAllIDs();
    }

    @Override
    public String generateNextSupplierID() throws SQLException {
        return supplierDAO.generateNextID();
    }
}
