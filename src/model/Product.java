package model;

public class Product {
    
    private String name;
    private String image;
    private String productID;
    private String snackID;
    private String drinkID;
    private double price;
    private int qty;

    // Updated constructor to include snackID and drinkID
    public Product(String productID, String name, double price, String image, String snackID, String drinkID) {
        this.productID = productID;
        this.name = name;
        this.price = price;
        this.qty = 1;
        this.image = image;
        this.snackID = snackID;
        this.drinkID = drinkID; 
    }

    public String getName() {
        return name;
    }
    
    public String getProductID() {
        return productID;
    }

    public String getSnackID() {
        return snackID; 
    }

    public String getDrinkID() {
        return drinkID; 
    }

    public double getPrice() {
        return price;
    }

    public int getQty() {
        return qty;
    }

    public void increaseQty() {
        this.qty++;
    }

    public double getTotalPrice() {
        return this.price * this.qty;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}