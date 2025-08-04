package techmart.service;

import techmart.model.Laptop;
import techmart.model.Product;
import techmart.model.Smartphone;
import techmart.model.Tablet;

import java.util.ArrayList;
import java.util.Scanner;

public class InventoryManager {
//    Arraylist
    ArrayList<Product> laptopsArrayList = new ArrayList<>();
    ArrayList<Product> smartphonesArrayList = new ArrayList<>();
    ArrayList<Product> tabletArrayList = new ArrayList<>();

//    Constructors
    public InventoryManager() {
        //Arraylist for add laptops
        laptopsArrayList.add(new Laptop("Lenovo",30000,9,"Intel 5","Windows 11"));
        laptopsArrayList.add(new Laptop("ASUS",35000,6,"Ryzan 5","Windows 11"));
        laptopsArrayList.add(new Laptop("Mac book",44000,4,"Apple M3 Pro","mac OS 14"));

        //Arraylist for add smartphones
        smartphonesArrayList.add(new Smartphone("Samsung",8000,7,"Android",5000,128));
        smartphonesArrayList.add(new Smartphone("Huawei",9000,16,"Android",4800,64));
        smartphonesArrayList.add(new Smartphone("iPhone",93000,4,"Apple",10000,1000));

        //Arraylist for add tablets
        tabletArrayList.add(new Tablet("Xiaomi",9400,3,"Android",11,"FHD"));
        tabletArrayList.add(new Tablet("Apple",18000,7,"Apple",10.9,"FHD"));
        tabletArrayList.add(new Tablet("Samsung",16000,8,"Android",11,"FHD"));
    }

//    Objects
    Laptop laptops = new Laptop();
    Smartphone smartphones = new Smartphone();
    Tablet tablets = new Tablet();
//    Show method
    public void Show() {
        System.out.println("Laptops: ");
        laptops.DisplayDetails(laptopsArrayList);
        System.out.println();
        System.out.println("Smartphones: ");
        smartphones.DisplayDetails(smartphonesArrayList);
        System.out.println();
        System.out.println("Tablets: ");
        tablets.DisplayDetails(tabletArrayList);
    }
//    Add method
    public void Add() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Product Type from (Laptop / Smartphone / Tablet):");
        String type = scanner.nextLine().trim().toLowerCase();

        switch (type){
            case "laptop":
                System.out.print("Enter name: ");
                String laptop_name = scanner.nextLine();

                System.out.print("Enter price: ");
                double laptop_price = scanner.nextDouble();

                System.out.print("Enter quantity: ");
                int laptp_quantity = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Enter processor: ");
                String processor = scanner.nextLine();

                System.out.print("Enter operating system: ");
                String os = scanner.next();

                laptopsArrayList.add(new Laptop(laptop_name, laptop_price, laptp_quantity, processor, os));
                System.out.println("✅ Laptop added successfully!");
                break;

            case "smartphone":
                System.out.print("Enter name: ");
                String phone_name = scanner.nextLine();

                System.out.print("Enter price: ");
                double phone_price = scanner.nextDouble();

                System.out.print("Enter quantity: ");
                int phone_quantity = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Enter operating system: ");
                String phoneOS = scanner.nextLine();

                System.out.print("Enter battery (mA): ");
                int battery = scanner.nextInt();

                System.out.print("Enter storage (GB): ");
                int storage = scanner.nextInt();

                smartphonesArrayList.add(new Smartphone(phone_name, phone_price, phone_quantity, phoneOS, battery, storage));
                System.out.println("✅ Smartphone added successfully!");
                break;

            case "tablet":
                System.out.print("Enter name: ");
                String tablet_name = scanner.nextLine();

                System.out.print("Enter price: ");
                double tablet_price = scanner.nextDouble();

                System.out.print("Enter quantity: ");
                int tablet_quantity = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Enter operating system: ");
                String tabletOS = scanner.nextLine();

                System.out.print("Enter screen size (inches): ");
                double screenSize = scanner.nextDouble();
                scanner.nextLine();

                System.out.print("Enter Screen Quality: ");
                String resolution = scanner.nextLine();

                tabletArrayList.add(new Tablet(tablet_name, tablet_price, tablet_quantity, tabletOS, screenSize, resolution));
                System.out.println("✅ Tablet added successfully!");
                break;

            default:
                System.out.println("❌ Invalid product type.");
        }
    }

// Method display low in the stock
    public void DisplayLowInStock(){
        ArrayList<Product> low_stock_laptops = new ArrayList<>();
        for (int i=0;i<laptopsArrayList.size();i++){
            if (laptopsArrayList.get(i).getQuantity() < 5) {
                low_stock_laptops.add(laptopsArrayList.get(i));
            }
        }
        System.out.println("Low-Stock Laptops: ");
        Check(low_stock_laptops);
        laptops.DisplayDetails(low_stock_laptops);

        ArrayList<Product> low_stock_phones = new ArrayList<>();
        for (int i=0;i<smartphonesArrayList.size();i++){
            if (smartphonesArrayList.get(i).getQuantity() < 5) {
                low_stock_phones.add(smartphonesArrayList.get(i));
            }
        }
        System.out.println("Low-Stock Smartphones: ");
        Check(low_stock_phones);
        laptops.DisplayDetails(low_stock_phones);

        ArrayList<Product> low_stock_tablets = new ArrayList<>();
        for (int i=0;i<tabletArrayList.size();i++){
            if (smartphonesArrayList.get(i).getQuantity() < 5) {
                low_stock_tablets.add(tabletArrayList.get(i));
            }
        }
        System.out.println("Low-Stock Tablets: ");
        Check(low_stock_tablets);
        laptops.DisplayDetails(low_stock_tablets);

    }

    public void Check(ArrayList<Product> products){
        if (products.isEmpty()){
            System.out.println("Not Found");
        }
    }
//    Search method
    public void Search(String name) {
        System.out.println("In laptops: ");
        laptops.Search(laptopsArrayList,name);
        System.out.println("In Smartphones: ");
        smartphones.Search(smartphonesArrayList,name);
        System.out.println("In Tablets: ");
        tablets.Search(tabletArrayList,name);
    }

//    sort Method
    public void ShowSortByName(){
        System.out.println("Laptops: ");
        laptops.SortByName(laptopsArrayList);
        System.out.println("Smartphones");
        smartphones.SortByName(smartphonesArrayList);
        System.out.println("Tablets: ");
        tablets.SortByName(tabletArrayList);
    }

    public void ShowSortByPrice(){
        System.out.println("Laptops: ");
        laptops.SortByPrice(laptopsArrayList);
        System.out.println("Smartphones");
        smartphones.SortByPrice(smartphonesArrayList);
        System.out.println("Tablets: ");
        tablets.SortByPrice(tabletArrayList);
    }


}
