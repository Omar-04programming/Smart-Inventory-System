package techmart.model;

import techmart.service.Discount;

import java.util.ArrayList;

public class Smartphone extends Product implements Discount {
//      Specific Attributes
    private String type;
    private int battery;
    private int storage;

//    Constructors
    public Smartphone(String name, double price, int quantity, String type, int battery, int storage) {
        super(name, price, quantity);
        this.type = type;
        this.battery = battery;
        this.storage = storage;
    }

    public Smartphone() {}

//    Gets Method for Attributes
    public String getType() {
        return type;
    }

    public int getBattery() {
        return battery;
    }

    public int getStorage() {
        return storage;
    }

//  Methods
//  Display Details Method
    @Override
    public void DisplayDetails(ArrayList<Product> productArrayList) {
        for (int i=0; i<productArrayList.size(); i++) {
            Product product = productArrayList.get(i);
            System.out.println("Product number(" + (i+1) + "): ");
            System.out.print("Name: " + product.getName() + " | ");
            System.out.print("Price (After Discount 5%): " + ApplyDiscount(product.getPrice()) + "$ | ");
            System.out.print("Quantity: " + product.getQuantity() + " | ");
            if (product instanceof Smartphone smartphone){
                System.out.print("Type: " + smartphone.getType() + " | ");
                System.out.print("Battery: " + smartphone.getBattery() + " MA | ");
                System.out.println("Storage: " + smartphone.getBattery() + " GB");
            }
            CheckQuantity(product.getQuantity());
            System.out.println("------------------------");
        }
    }

//    Discount Methods
    @Override
    public double ApplyDiscount(double price) {
        return price * 0.95;
    }
}
