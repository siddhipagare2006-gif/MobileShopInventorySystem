
package inventory;

public class seller {

    private int sellerId;
    private String sellerName;
    private String shopName;
    private String contactNumber;

    // Constructor
    public seller(int sellerId, String sellerName,
                  String shopName, String contactNumber) {

        this.sellerId = sellerId;
        this.sellerName = sellerName;
        this.shopName = shopName;
        this.contactNumber = contactNumber;
    }

    // Getters
    public int getSellerId() {
        return sellerId;
    }

    public String getSellerName() {
        return sellerName;
    }

    public String getShopName() {
        return shopName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    // Display Seller Details
    public void displaySeller() {

        System.out.println("Seller ID: " + sellerId);
        System.out.println("Seller Name: " + sellerName);
        System.out.println("Shop Name: " + shopName);
        System.out.println("Contact Number: " + contactNumber);
    }
}
