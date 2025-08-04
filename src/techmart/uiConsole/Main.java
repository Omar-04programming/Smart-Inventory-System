package techmart.uiConsole;

import techmart.model.Product;
import techmart.service.InventoryManager;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InventoryManager inventoryManager = new InventoryManager();

        boolean open = true;

        while (open){
            System.out.println("Menu-Driven Console App: ");
            System.out.println(" (1) View all products \n (2) Add a product \n (3) Show low-stock items \n (4)Search \n (5) Exit");
            int choice = scanner.nextInt();
            switch (choice){
                case 1:
                    System.out.println("  (1) Show without sort \n  (2) Sort by Name \n  (3) Sort by Price");
                    int sort = scanner.nextInt();
                    switch (sort){
                        case 1:
                            inventoryManager.Show();
                            break;
                        case 2:
                            inventoryManager.ShowSortByName();
                            break;
                        case 3:
                            inventoryManager.ShowSortByPrice();
                            break;
                    }
                    break;
                case 2:
                    inventoryManager.Add();
                    break;
                case 3:
                    inventoryManager.DisplayLowInStock();
                    break;
                case 4:
                    System.out.println("Enter your product name: ");
                    String search = scanner.next();
                    inventoryManager.Search(search);
                    break;
                case 5:
                    System.out.println("You Exist !!");
                    System.exit(0);
                default:
                    System.out.println("Please Enter a \"valid\" Choice");

            }
        }


    }
}