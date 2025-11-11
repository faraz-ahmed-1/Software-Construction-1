package assigment;


import java.util.*;
//File: OrderDemo.java
//Clean Code implementation of UML Figure 4 (Order & Shipping)
//Author: [Your Name]
//Date: [Current Date]

import java.time.LocalDate;

/**
* Demonstrates the Open/Closed Principle.
* The Order class depends only on the Shipping interface,
* so new shipping types can be added without changing existing code.
*/
public class Main {

 public static void main(String[] args) {
     // Example: Ground shipping
     Order groundOrder = new Order(120, 80, new GroundShipping());
     displayOrderSummary("Ground Shipping", groundOrder);

     // Example: Air shipping
     Order airOrder = new Order(50, 20, new AirShipping());
     displayOrderSummary("Air Shipping", airOrder);

     // Example: Adding a new shipping type (without modifying Order)
     Order seaOrder = new Order(200, 300, new SeaShipping());
     displayOrderSummary("Sea Shipping", seaOrder);
 }

 // Extracted method for displaying order details (Clean Code principle)
 private static void displayOrderSummary(String title, Order order) {
     System.out.println("=== " + title + " ===");
     System.out.println("Total Cost: $" + order.getShippingCost());
     System.out.println("Estimated Delivery Date: " + order.getShippingDate());
     System.out.println("----------------------------\n");
 }
}

/**
* Order class depends only on the Shipping interface.
* It delegates cost and date calculations to the Shipping strategy.
*/
class Order {

 private final double total;
 private final double totalWeight;
 private final Shipping shipping;

 public Order(double total, double totalWeight, Shipping shipping) {
     this.total = total;
     this.totalWeight = totalWeight;
     this.shipping = shipping;
 }

 public double getTotal() {
     return total;
 }

 public double getTotalWeight() {
     return totalWeight;
 }

 public double getShippingCost() {
     return shipping.getCost(this);
 }

 public LocalDate getShippingDate() {
     return shipping.getDate(this);
 }
}

/**
* Shipping interface — abstraction for all shipping strategies.
*/
interface Shipping {
 double getCost(Order order);
 LocalDate getDate(Order order);
}

/**
* Ground shipping implementation.
*/
class GroundShipping implements Shipping {

 @Override
 public double getCost(Order order) {
     // Free ground shipping for big orders
     if (order.getTotal() > 100) {
         return 0;
     }
     // Otherwise, $1.5 per kilogram, $10 minimum
     return Math.max(10, order.getTotalWeight() * 1.5);
 }

 @Override
 public LocalDate getDate(Order order) {
     return LocalDate.now().plusDays(5); // 5 days delivery
 }
}

/**
* Air shipping implementation.
*/
class AirShipping implements Shipping {

 @Override
 public double getCost(Order order) {
     // $5 per kilogram, $20 minimum
     return Math.max(20, order.getTotalWeight() * 5);
 }

 @Override
 public LocalDate getDate(Order order) {
     return LocalDate.now().plusDays(2); // 2 days delivery
 }
}

/**
* New shipping type — SeaShipping.
* Added without modifying existing Order or Shipping classes.
*/
class SeaShipping implements Shipping {

 @Override
 public double getCost(Order order) {
     // $2 per kilogram, $15 minimum
     return Math.max(15, order.getTotalWeight() * 2);
 }

 @Override
 public LocalDate getDate(Order order) {
     return LocalDate.now().plusDays(10); // 10 days delivery
 }
}