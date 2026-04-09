/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package group_1.java_cafe_bean;

/**
 *
 * @author anele
 */
public class Customer {
    protected String cusName;
    protected int points;
    
    //constructor

    public Customer(String cusName, int points) {
        this.cusName = cusName;
        this.points = points;
    }
//getter and setters
    public String getCusName() {
        return cusName;
    }

    public void setCusName(String cusName) {
        this.cusName = cusName;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }
    
    
    public void addPoints() { //adding points
        points += 10;
        System.out.println("You just bought our coffee");
        System.out.println("10 points added to your current points: " + points);
    }
    
    public void redeemPoints() {
        if (points >= 50) {
            points -= 50;
            System.out.println("Redeemed successfully!");
            System.out.println("Remaining points: " + points);
            
        }else{
            System.out.println("Not enough points to redeem, get atleast 50");
        }
    }
    
    public void displayStatus(){
        System.out.println("*".repeat(10) + "CUSTOMER PROFILE" + "*".repeat(10));
        System.out.println("Name: " + cusName);
        System.out.println("Points: " + points);
        System.out.println("*".repeat(20));
    }
}
