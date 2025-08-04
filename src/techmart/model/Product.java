package techmart.model;

import java.util.ArrayList;

public abstract class Product {
//    Attributes
    private String name;
    private double price;
    private int quantity;

//    Constructor
    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public Product() {
    }

    //    Gets Methods for Attributes
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

//    Display Details Method
public void DisplayDetails(ArrayList<Product> productArrayList) {
    for (int i=0; i<productArrayList.size(); i++) {
        Product product = productArrayList.get(i);
        System.out.println("Product number(" + (i+1) + "): ");
        System.out.print("Name: " + product.getName() + " | ");
        System.out.print("Price: " + product.getPrice() + "$ | ");
        System.out.print("Quantity: " + product.getQuantity() + " | ");
        CheckQuantity(product.getQuantity());
        System.out.println("------------------------");
    }
}

//    Bubble Sort Method -> Products by name
    public void SortByName(ArrayList<Product> product ) {
        int n = product.size();
        Product temp;
        for (int i=0; i<n-1; i++){
            for (int j=0; j<n-i-1; j++){
                int index = 0;
                while ((int)product.get(j).getName().toLowerCase().charAt(index) == (int)product.get(j+1).getName().toLowerCase().charAt(index)){
                    index++;
                }
                if ((int)product.get(j).getName().toLowerCase().charAt(index) > (int)product.get(j+1).getName().toLowerCase().charAt(index) ){
                    temp = product.get(j);
                    product.set(j,product.get(j+1));
                    product.set(j+1,temp);
                }
            }
        }
        DisplayDetails(product);
    }

//    Bubble Sort Method -> products by price
    public void SortByPrice(ArrayList<Product> product ) {
        int n = product.size();
         Product temp;
        for (int i=0; i<n-1; i++){
            for (int j=0; j<n-i-1; j++){
                if (product.get(j).getPrice() < product.get(j+1).getPrice()){
                    temp = product.get(j);
                    product.set(j,product.get(j+1));
                    product.set(j+1,temp);
                }
            }
        }
        DisplayDetails(product);
    }

//    Linear Search Method -> products by name
    public void Search(ArrayList<Product> product , String name){
        int index=0;
        for (int i=0; i<product.size(); i++){
            if (product.get(i).getName().equalsIgnoreCase(name)){
                index = 1;
                System.out.print(product.get(i).getName());
                break;
            }
        }
        if (index == 1){
            System.out.println(" Found ✅");
        }else {
            System.out.print(name);
            System.out.println(" Not Found ❌");
        }
    }

//    Method to check quantity
    public void CheckQuantity(int quantity){
        System.out.print("Status: ");
        if (quantity < 5 && quantity != 0){
            System.out.println("Low-Stock products");
        } else if (quantity >= 5){
            System.out.println("In Stock");
        } else {
            System.out.println("Out Of Stock");
        }
    }

}
