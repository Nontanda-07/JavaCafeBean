/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package group_1.java_cafe_bean;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author anele
 */
public class CustomerTest {
    
    public CustomerTest() {
    }

    @Test
    public void testInitialPoints() {
        Customer n = new Customer("Nancy", 0);
        int expected = 0;
        int actual = n.getPoints();
        
        Assertions.assertEquals(expected, actual);
        
        
        
    }

    @Test
    public void testAddPoints() {
        Customer p = new Customer("Nancy", 10);
        int expected = 10;
        int actual = p.getPoints();
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void testRedeemSuccess() {
        Customer p = new Customer("Nancy", 50);
        int expected = 0;
         p.redeemPoints();
         Assertions.assertEquals(expected, p.getPoints());
        
        
        
    }

    @Test
    public void testRedeemFailure() {
        Customer p = new Customer("Nancy", 10);
        int expected = 10;
        p.addPoints();
        
        Assertions.assertEquals( expected, p.getPoints());
    }

}