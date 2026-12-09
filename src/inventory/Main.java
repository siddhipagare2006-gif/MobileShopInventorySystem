
package inventory;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        InventoryService service = new InventoryService();

        Sales sales = new Sales();
        Purchase purchase = new Purchase();

        // Fixed Mobile Shop Products
        service.addProduct(new Product(101, "iPhone 15", 65000, 5, "Mobile"));
        service.addProduct(new Product(102, "Samsung Galaxy S24", 55000, 8, "Mobile"));
        service.addProduct(new Product(103, "Redmi Note 13", 16000, 15, "Mobile"));
        service.addProduct(new Product(104, "OnePlus Nord CE 4", 25000, 10, "Mobile"));
        service.addProduct(new Product(105, "Realme Narzo 70", 14000, 12, "Mobile"));
        service.addProduct(new Product(106, "Mobile Charger", 500, 30, "Accessories"));
        service.addProduct(new Product(107, "Earphones", 800, 25, "Accessories"));
        service.addProduct(new Product(108, "Mobile Cover", 300, 40, "Accessories"));

        int choice;

        do {

            System.out.println("\n==================================");
            System.out.println("   MOBILE SHOP INVENTORY SYSTEM");
            System.out.println("==================================");

            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Purchase Stock");
            System.out.println("7. Sell Product");
            System.out.println("8. Low Stock Alert");
            System.out.println("9. Exit");

            System.out.print("\nEnter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

            case 1:

                System.out.print("Enter Product ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Product Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Price: ");
                double price = sc.nextDouble();

                System.out.print("Enter Quantity: ");
                int quantity = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Category: ");
                String category = sc.nextLine();

                Product p = new Product(id, name, price,
                        quantity, category);

                service.addProduct(p);
                break;

            case 2:

                service.viewProducts();
                break;

            case 3:

                System.out.print("Enter Product ID to Search: ");
                int searchId = sc.nextInt();

                service.searchProduct(searchId);
                break;

            case 4:

                System.out.print("Enter Product ID to Update: ");
                int updateId = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter New Product Name: ");
                String newName = sc.nextLine();

                System.out.print("Enter New Price: ");
                double newPrice = sc.nextDouble();

                System.out.print("Enter New Quantity: ");
                int newQuantity = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter New Category: ");
                String newCategory = sc.nextLine();

                service.updateProduct(updateId, newName,
                        newPrice, newQuantity, newCategory);
                break;

            case 5:

                System.out.print("Enter Product ID to Delete: ");
                int deleteId = sc.nextInt();

                service.deleteProduct(deleteId);
                break;

            case 6:

                System.out.print("Enter Product ID: ");
                int purchaseId = sc.nextInt();

                System.out.print("Enter Purchase Quantity: ");
                int purchaseQty = sc.nextInt();

                purchase.purchaseStock(service, purchaseId, purchaseQty);
                break;

            case 7:

                System.out.print("Enter Product ID: ");
                int sellId = sc.nextInt();

                System.out.print("Enter Selling Quantity: ");
                int sellQty = sc.nextInt();

                sales.sellProduct(service, sellId, sellQty);
                break;

            case 8:

                service.lowStockAlert();
                break;

            case 9:

                System.out.println(
                    "Thank You for Using Mobile Shop Inventory System!");

                break;

            default:

                System.out.println("Invalid Choice! Please Try Again.");
            }

        } while (choice != 9);

        sc.close();
    }
}
