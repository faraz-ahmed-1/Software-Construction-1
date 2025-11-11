package assignment;
//File: CompanyDemo.java
//Clean code implementation of UML Figure 3 (Company and Employees)
//Author: [Your Name]
//Date: [Current Date]

import java.util.*;

/**
* Demonstrates Dependency Inversion and Abstraction.
* Company interacts only with the Employee interface,
* not with specific employee classes.
*/
public class Main {

 public static void main(String[] args) {
     Company gameDev = new GameDevCompany();
     Company outsourcing = new OutsourcingCompany();

     System.out.println("=== Game Development Company ===");
     gameDev.createSoftware();

     System.out.println("\n=== Outsourcing Company ===");
     outsourcing.createSoftware();
 }
}

/**
* The high-level Company class depends only on the abstraction (Employee interface).
*/
abstract class Company {

 /**
  * Returns the employees that belong to this company.
  * Subclasses must define which employee types they have.
  */
 protected abstract List<Employee> getEmployees();

 /**
  * Creates software using the employees returned by getEmployees().
  * Demonstrates inversion of dependency (no direct link to concrete classes).
  */
 public void createSoftware() {
     List<Employee> employees = getEmployees();
     System.out.println("Company is creating software...");
     for (Employee employee : employees) {
         employee.doWork();
     }
     System.out.println("Software project completed successfully!");
 }
}

/**
* Employee interface defines a common contract for all employees.
*/
interface Employee {
 void doWork();
}

/**
* Concrete employee: Designer.
*/
class Designer implements Employee {
 @Override
 public void doWork() {
     System.out.println("Designer: Creating UI/UX design assets...");
 }
}

/**
* Concrete employee: Artist.
*/
class Artist implements Employee {
 @Override
 public void doWork() {
     System.out.println("Artist: Drawing 2D and 3D game characters...");
 }
}

/**
* Concrete employee: Programmer.
*/
class Programmer implements Employee {
 @Override
 public void doWork() {
     System.out.println("Programmer: Writing clean, efficient code...");
 }
}

/**
* Concrete employee: Tester.
*/
class Tester implements Employee {
 @Override
 public void doWork() {
     System.out.println("Tester: Running test cases and fixing bugs...");
 }
}

/**
* A concrete company specializing in game development.
*/
class GameDevCompany extends Company {

 @Override
 protected List<Employee> getEmployees() {
     // Extract method for creating employees
     return createGameDevTeam();
 }

 private List<Employee> createGameDevTeam() {
     List<Employee> team = new ArrayList<>();
     team.add(new Designer());
     team.add(new Artist());
     return team;
 }
}

/**
* A concrete company focusing on outsourcing software development.
*/
class OutsourcingCompany extends Company {

 @Override
 protected List<Employee> getEmployees() {
     // Extract method for creating employees
     return createOutsourcingTeam();
 }

 private List<Employee> createOutsourcingTeam() {
     List<Employee> team = new ArrayList<>();
     team.add(new Programmer());
     team.add(new Tester());
     return team;
 }
}