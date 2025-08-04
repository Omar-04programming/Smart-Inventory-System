package techmart.model;

import techmart.service.Discount;

import java.util.ArrayList;

public class Laptop extends Product implements Discount {
//    Specific Attributes
    private String processor;
    private String operating_system;

//    Constructors
    public Laptop(String name, double price, int quantity, String processor, String operating_system) {
        super(name, price, quantity);
        this.processor = processor;
        this.operating_system = operating_system;
    }

    public Laptop() {}

//    Gets Method for Attributes
    public String getProcessor() {
        return processor;
    }

    public String getOperating_system() {
        return operating_system;
    }

//  Methods
//  Display Details Method
    @Override
    public void DisplayDetails(ArrayList<Product> productArrayList) {
        for (int i=0; i<productArrayList.size(); i++) {
            Product product = productArrayList.get(i);
            System.out.println("Product number(" + (i+1) + "): ");
            System.out.print("Name: " + product.getName() + " | ");
            System.out.print("Price (After Discount 10%): " + ApplyDiscount(product.getPrice()) + "$ | ");
            System.out.print("Quantity: " + product.getQuantity() + " | ");
            if (product instanceof Laptop laptop){
                System.out.print("Processor: " + laptop.getProcessor() + " | ");
                System.out.println("Operating System: " + laptop.getOperating_system());
            }
            CheckQuantity(product.getQuantity());
            System.out.println("------------------------");
        }
    }

//    Discount Methods
    @Override
    public double ApplyDiscount(double price) {
        return price * 0.9;
    }


}
