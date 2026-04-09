/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package group_1.java_cafe_bean;

import java.util.Scanner;

/**
 *
 * @author anele
 */
public class Java_Cafe_Bean {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter your name Please: ");
        String cusName = sc.nextLine();
        int points = 0;
        
        
        //customer class
        Customer cust = new Customer(cusName, points);
        
        
            System.out.println("*".repeat(10) + "JAVA BEAN CAFE" + "*".repeat(10));
            System.out.println("1. Buy Coffee");
            System.out.println("1. Redeem Points");
            System.out.println("1. View Profile");
            System.out.println("1. Exit");
            
        int userInput = Integer.parseInt(sc.nextLine());
        
        switch (userInput) {
            case 1:
                cust.addPoints();
                break;
            case 2: 
                cust.redeemPoints();
                break;
            case 3: 
                cust.displayStatus();
                break;
            case 4:
                System.out.println("Thank you for choosing our Cafe, have a lovely day");
                break;
            default:
                System.out.println("Invalid option. Try again.");
        }
    }
}
