
package inventory;

import java.util.ArrayList;

public class InventoryService {

    ArrayList<Product> products = new ArrayList<>();

    // 1. Add Product
    public void addProduct(Product p) {

        for (Product product : products) {
            if (product.getProductId() == p.getProductId()) {
                System.out.println("Product ID Already Exists!");
                return;
            }
        }

        if (p.getPrice() <= 0 || p.getQuantity() < 0) {
            System.out.println("Invalid Price or Quantity!");
            return;
        }

        products.add(p);

        System.out.println("Product Added Successfully!");
    }

    // 2. View Products
    public void viewProducts() {

        if (products.isEmpty()) {
            System.out.println("No Products Available!");
            return;
        }

        for (Product p : products) {
            p.displayProduct();
        }
    }

    // 3. Search Product
    public void searchProduct(int id) {

        for (Product p : products) {

            if (p.getProductId() == id) {
                p.displayProduct();
                return;
            }
        }

        System.out.println("Product Not Found!");
    }

    // 4. Update Product
    public void updateProduct(int id, String name,
            double price, int quantity, String category) {

        for (Product p : products) {

            if (p.getProductId() == id) {

                if (price <= 0 || quantity < 0) {
                    System.out.println("Invalid Price or Quantity!");
                    return;
                }

                p.setProductName(name);
                p.setPrice(price);
                p.setQuantity(quantity);
                p.setCategory(category);

                System.out.println("Product Updated Successfully!");
                return;
            }
        }

        System.out.println("Product Not Found!");
    }

    // 5. Delete Product
    public void deleteProduct(int id) {

        boolean removed = products.removeIf(
                p -> p.getProductId() == id);

        if (removed) {
            System.out.println("Product Deleted Successfully!");
        } else {
            System.out.println("Product Not Found!");
        }
    }

    // 6. Purchase Stock
    public void purchaseStock(int id, int qty) {

        for (Product p : products) {

            if (p.getProductId() == id) {

                if (qty <= 0) {
                    System.out.println("Invalid Quantity!");
                    return;
                }

                p.setQuantity(p.getQuantity() + qty);

                System.out.println("Stock Purchased Successfully!");
                return;
            }
        }

        System.out.println("Product Not Found!");
    }

 // Sell Product
    public void sellProduct(int id, int qty) {

        for (Product p : products) {

            if (p.getProductId() == id) {

                if (qty <= 0) {
                    System.out.println("Invalid Quantity!");
                }
                else if (p.getQuantity() >= qty) {

                    p.setQuantity(p.getQuantity() - qty);

                    System.out.println("Product Sold Successfully!");
                }
                else {
                    System.out.println("Insufficient Stock!");
                }

                return;
            }
        }

        System.out.println("Product Not Found!");
    }

    // 8. Low Stock Alert
    public void lowStockAlert() {

        boolean found = false;

        for (Product p : products) {

            if (p.getQuantity() <= 5) {
                p.displayProduct();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Low Stock Products!");
        }
    }
}
