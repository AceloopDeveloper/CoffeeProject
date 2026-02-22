
package com.mycompany.coffeeproject;
import java.util.Scanner;
public class CoffeeProject {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        double grandTotal = 0;
        String order;
        int quantity;
        String receipt = "";

        System.out.println("------COFFEE MENU------\n"
                        + "Espresso         P120\n"
                        + "Americano        P130\n"
                        + "Capuccino        P175\n"
                        + "Latte            P180\n"
                        + "Macchiato        P145\n"
                        + "Black coffee     P100\n");
        
        while(true){
            System.out.print("\n(Press X to exit)\n");
        System.out.print("Enter Order: ");
        order = input.nextLine();
        if(order.equalsIgnoreCase("x")){
            break;
        }
        System.out.print("Enter Quantity: ");
        quantity = input.nextInt();
        input.nextLine();
        
        double total = 0;
        
        if(order.equalsIgnoreCase("Espresso")){
            double EspressoPrice = 120;
            System.out.print("\nYour order: " + quantity + "x " + order);
            total = EspressoPrice * quantity;
        } else if(order.equalsIgnoreCase("Americano")){
            double AmericanoPrice = 130;
            System.out.print("\nYour order: " + quantity + "x " + order);
            total = AmericanoPrice * quantity;
        } else if(order.equalsIgnoreCase("Capuccino")){
            double CapuccinoPrice = 175;
            System.out.print("\nYour order: " + quantity + "x " + order);
            total = CapuccinoPrice * quantity;
        } else if(order.equalsIgnoreCase("Latte")){
            double LattePrice = 180;
            System.out.print("\nYour order: " + quantity + "x " + order);
            total = LattePrice * quantity;
        } else if(order.equalsIgnoreCase("Macchiato")){
            double MacchiatoPrice = 180;
            System.out.print("\nYour order: " + quantity + "x " + order);
            total = MacchiatoPrice * quantity;
        } else if(order.equalsIgnoreCase("Black coffee")){
            double BCPrice = 100;
            System.out.print("\nYour order: " + quantity + "x " + order);
            total = BCPrice * quantity;
        } else {
            System.out.println("Invalid order. Please Try Again! ");
        }
        
       
        
        System.out.println("\nTotal: " + total);
        grandTotal = grandTotal +  total;
        receipt += quantity + "x " + order + " - P" + total + "\n";

        
        
        }
        
        
        
        System.out.println("\n------RECEIPT------");
        System.out.println(receipt);
        System.out.println("Total Price: P" + grandTotal);
        
        if(grandTotal >= 600){
            double discount = 0;
            discount = grandTotal * 0.10;
            double FinalAmount = grandTotal - discount;
            System.out.println("Discounted Price (10%): " + FinalAmount);
        } 
       
        
        System.out.println("\nTHANK YOU FOR ORDERING! ");
        
 
        
    }
}
