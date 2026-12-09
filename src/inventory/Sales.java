
package inventory;

public class Sales {

    // Sell Product
    public void sellProduct(InventoryService service,
                            int productId, int quantity) {

        for (Product p : service.products) {

            if (p.getProductId() == productId) {

                if (quantity <= 0) {

                    System.out.println("Invalid Quantity!");

                }
                else if (p.getQuantity() >= quantity) {

                    double totalAmount = p.getPrice() * quantity;

                    // Reduce Stock
                    p.setQuantity(p.getQuantity() - quantity);

                    // Display Sales Details
                    System.out.println("\n===== SALES DETAILS =====");

                    System.out.println("Product Sold Successfully!");
                    System.out.println("Product ID: " + p.getProductId());
                    System.out.println("Product Name: " + p.getProductName());
                    System.out.println("Price: Rs. " + p.getPrice());
                    System.out.println("Quantity Sold: " + quantity);
                    System.out.println("Total Bill: Rs. " + totalAmount);

                    // Display Remaining Stock
                    System.out.println("Remaining Stock: " + p.getQuantity());

                    System.out.println("=========================");
                }
                else {

                    System.out.println("Insufficient Stock!");
                    System.out.println("Available Stock: " + p.getQuantity());

                }

                return;
            }
        }

        System.out.println("Product Not Found!");
    }
}
