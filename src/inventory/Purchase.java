
package inventory;

public class Purchase {

    // Purchase Stock
    public void purchaseStock(InventoryService service,
                              int productId, int quantity) {

        for (Product p : service.products) {

            if (p.getProductId() == productId) {

                if (quantity <= 0) {
                    System.out.println("Invalid Quantity!");
                    return;
                }

                p.setQuantity(p.getQuantity() + quantity);

                System.out.println("Stock Purchased Successfully!");
                System.out.println("Product Name: " + p.getProductName());
                System.out.println("Purchased Quantity: " + quantity);
                System.out.println("Available Stock: " + p.getQuantity());

                return;
            }
        }

        System.out.println("Product Not Found!");
    }
}
