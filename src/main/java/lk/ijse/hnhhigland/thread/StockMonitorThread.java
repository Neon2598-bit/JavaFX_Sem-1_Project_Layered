package lk.ijse.hnhhigland.thread;

import javafx.application.Platform;
import javafx.scene.control.Label;
import lk.ijse.hnhhigland.bo.custom.InventoryBO;
import lk.ijse.hnhhigland.bo.custom.impl.InventoryBOImpl;
import lk.ijse.hnhhigland.dto.ProductDTO;

import java.sql.SQLException;
import java.util.List;

public class StockMonitorThread extends Thread {

    private final Label stockLabel;
    private volatile boolean running = true;
    private int currentIndex = 0;

    private final InventoryBO inventoryBO =  new InventoryBOImpl();

    public StockMonitorThread(Label stockLabel) {
        this.stockLabel = stockLabel;
        // Set as a daemon thread - will terminate when the main application closes
        setDaemon(true);
        // Set the thread name for debugging
        setName("StockMonitorThread");
    }

    @Override
    public void run() {
        while (running) {
            try {
                // Fetch low stock products from database
                List<ProductDTO> lowStockProducts = inventoryBO.getLowStockProducts();

                if (lowStockProducts.isEmpty()) {
                    // No low stock items - show "Good" status
                    updateLabel("Good", "#10B981"); // Green color
                } else {
                    // Rotate through low stock items
                    ProductDTO product = lowStockProducts.get(currentIndex);

                    // Determine color based on severity
                    String color;
                    String status;

                    if (product.getItemQuantity() == 0) {
                        color = "#EF4444"; // Red - Out of stock
                        status = "OUT OF STOCK: ";
                    } else if (product.getItemQuantity() < product.getReOrderLevel()) {
                        color = "#F59E0B"; // Orange - Below reorder level
                        status = "LOW: ";
                    } else {
                        color = "#EAB308"; // Yellow - At reorder level
                        status = "AT : ";
                    }

                    // Format the message
                    String message = status + product.getItemName() + " (" + product.getItemQuantity() + ")";
                    updateLabel(message, color);

                    // Move to next item in rotation
                    currentIndex = (currentIndex + 1) % lowStockProducts.size();
                }

                // Sleep for 3 seconds before next update
                Thread.sleep(1000);

            } catch (SQLException e) {
                // Handle database errors
                Platform.runLater(() -> {
                    stockLabel.setText("Error");
                    stockLabel.setStyle("-fx-text-fill: #EF4444;");
                });
                e.printStackTrace();

                // Wait longer on error to avoid spam
                try {
                    Thread.sleep(10000);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    break;
                }

            } catch (InterruptedException e) {
                // Thread was interrupted - stop running
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    private void updateLabel(String text, String color) {
        Platform.runLater(() -> {
            stockLabel.setText(text);
            stockLabel.setStyle("-fx-text-fill: " + color + ";");
        });
    }
}