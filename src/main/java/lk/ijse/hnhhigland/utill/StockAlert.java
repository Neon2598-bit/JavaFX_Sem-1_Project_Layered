package lk.ijse.hnhhigland.utill;

import javafx.scene.control.Alert;
import lk.ijse.hnhhigland.bo.custom.InventoryBO;
import lk.ijse.hnhhigland.bo.custom.impl.InventoryBOImpl;
import lk.ijse.hnhhigland.dto.ProductDTO;

import java.sql.SQLException;
import java.util.List;

public class StockAlert {
    private final InventoryBO inventoryBO =  new InventoryBOImpl();
    public void checkLowStockItems() {
        try {
            List<ProductDTO> lowStockProducts = inventoryBO.getLowStockProducts();

            if (!lowStockProducts.isEmpty()) {
                StringBuilder message = new StringBuilder("⚠️ LOW STOCK ALERT!\n\n");
                message.append("The following items need reordering:\n\n");

                for (ProductDTO product : lowStockProducts) {
                    message.append(String.format("• %s - %s\n  Current Qty: %d | Re-order Level: %d\n\n",
                            product.getItemID(),
                            product.getItemName(),
                            product.getItemQuantity(),
                            product.getReOrderLevel()
                    ));
                }

                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Low Stock Warning");
                alert.setHeaderText("Items Below Re-order Level");
                alert.setContentText(message.toString());
                alert.showAndWait();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Error checking stock levels: " + e.getMessage()).show();
        }
    }
}
