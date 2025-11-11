package assignment;


//File: TransportDemo.java
//Clean code implementation of UML Figure 2 (Composition Principle)
//Author: [Your Name]
//Date: [Current Date]

/**
* Demonstrates composition — combining Engine and Driver interfaces
* to create flexible Transport behavior.
*/
public class Main {

 public static void main(String[] args) {
     Engine combustionEngine = new CombustionEngine();
     Driver humanDriver = new Human();

     Transport truck = new Transport(combustionEngine, humanDriver);
     truck.deliver("Lahore", "Electronics");

     System.out.println("------");

     Engine electricEngine = new ElectricEngine();
     Driver robotDriver = new Robot();

     Transport robotTruck = new Transport(electricEngine, robotDriver);
     robotTruck.deliver("Karachi", "Medical Supplies");
 }
}

/**
* The main Transport class uses composition to include Engine and Driver.
* It delegates tasks to its components (engine and driver).
*/
class Transport {

 private final Engine engine;
 private final Driver driver;

 // Constructor Injection — promoting flexibility and testability
 public Transport(Engine engine, Driver driver) {
     this.engine = engine;
     this.driver = driver;
 }

 /**
  * Delivers cargo to a destination using the composed Engine and Driver.
  */
 public void deliver(String destination, String cargo) {
     System.out.println("Preparing transport...");
     startEngine();
     navigateTo(destination);
     unloadCargo(cargo);
 }

 // Extracted method: single responsibility for starting the engine
 private void startEngine() {
     System.out.println("Starting engine...");
     engine.move();
 }

 // Extracted method: single responsibility for navigation
 private void navigateTo(String destination) {
     System.out.println("Navigating...");
     driver.navigate(destination);
 }

 // Extracted method: single responsibility for unloading cargo
 private void unloadCargo(String cargo) {
     System.out.println("Delivering cargo: " + cargo);
     System.out.println("Cargo delivered successfully!\n");
 }
}

/**
* Engine interface — represents how transport moves.
*/
interface Engine {
 void move();
}

/**
* CombustionEngine implementation.
*/
class CombustionEngine implements Engine {
 @Override
 public void move() {
     System.out.println("Combustion engine: Vroom! Moving forward with fuel.");
 }
}

/**
* ElectricEngine implementation.
*/
class ElectricEngine implements Engine {
 @Override
 public void move() {
     System.out.println("Electric engine: Hummm! Moving forward silently with electricity.");
 }
}

/**
* Driver interface — represents navigation control.
*/
interface Driver {
 void navigate(String destination);
}

/**
* Human driver implementation.
*/
class Human implements Driver {
 @Override
 public void navigate(String destination) {
     System.out.println("Human driver: Driving carefully towards " + destination + ".");
 }
}

/**
* Robot driver implementation.
*/
class Robot implements Driver {
 @Override
 public void navigate(String destination) {
     System.out.println("Robot driver: Using GPS and sensors to reach " + destination + ".");
 }
}