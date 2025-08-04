package techmart.model;

import techmart.service.Discount;

import java.util.ArrayList;

public class Tablet extends Product implements Discount {
//    Specific Attributes
    private String type;
    private double screen_size;
    private String screen_quality;

//    Constructors
    public Tablet(String name, double price, int quantity, String type, double screen_size, String screen_quality) {
        super(name, price, quantity);
        this.type = type;
        this.screen_size = screen_size;
        this.screen_quality = screen_quality;
    }

    public Tablet() {}

//    Gets Method for Attributes
    public String getType() {
        return type;
    }

    public double getScreen_size() {
        return screen_size;
    }

    public String getScreen_quality() {
        return screen_quality;
    }

    //  Methods
//  Display Details Method
    @Override
    public void DisplayDetails(ArrayList<Product> productArrayList) {
        for (int i=0; i<productArrayList.size(); i++) {
            Product product = productArrayList.get(i);
            System.out.println("Product number(" + (i+1) + "): ");
            System.out.print("Name: " + product.getName() + " | ");
            System.out.print("Price (After Discount 7%): " + ApplyDiscount(product.getPrice()) + "$ | ");
            System.out.print("Quantity: " + product.getQuantity() + " | ");
            if (product instanceof Tablet tablet){
                System.out.print("Type: " + tablet.getType() + " | ");
                System.out.print("Screen Size: " + tablet.screen_size + " Inch | ");
                System.out.println("Screen Quality: " + tablet.screen_quality);
            }
            CheckQuantity(product.getQuantity());
            System.out.println("------------------------");
        }
    }

//    Discount Methods
    @Override
    public double ApplyDiscount(double price) {
        return price * 0.93;
    }
}



