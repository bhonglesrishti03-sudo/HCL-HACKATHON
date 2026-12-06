package FUNCTIONALINTERFACE;

import java.util.*;
import java.util.function.*;

public class Employee {

       //instance fields
        private int id;
        private String name;
        private double salary;

        // Constructor
        //A constructor to initialize those instance fields
        public Employee(int id, String name, double salary) {
            this.id = id;
            this.name = name;
            this.salary = salary;
        }

        // Getters - to get the values of the respective instance fields
        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public double getSalary() {
            return salary;
        }

        // Display employee details
        public void display() {
            System.out.println(
                    "ID: " + id +
                            ", Name: " + name +
                            ", Salary: ₹" + salary
            );
        }



    public static void main(String[] args) {

        // 1. Storing employee records
        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee(101, "Employee1", 35000));
        employees.add(new Employee(102, "Employee2", 55000));
        employees.add(new Employee(103, "Employee3", 45000));
        employees.add(new Employee(104, "Employee4", 60000));
        employees.add(new Employee(105, "Employee5", 30000));

        //A predicate takes input and returns a boolean output, It is used for testing or filtering data.
        // 2. Predicate: Filter employees with salary > 40000
        //we used employee object here because we were performing operations on the employee object
        Predicate<Employee> highSalary = emp -> emp.getSalary() > 40000;

        System.out.println("Employees earning more than 40000:");


        //the stream will help us filter the employee's with highSalary and  print them
        employees.stream()
                .filter(highSalary)
                .forEach(emp -> emp.display()); //acts as for(String emp : emp) { System.out.println(emp.display())}


        // 3. Function: Convert employee names to uppercase
        //A Function accepts one input and transforms it into an output.
        Function<Employee, String> upperCaseName =
                emp -> emp.getName().toUpperCase();


        System.out.println("\nEmployee names in uppercase:");

        employees.stream()
                .map(upperCaseName) //map creates a new array and works on each and every field present inside the list
                .forEach(name -> System.out.println(name));


        // 4. Consumer: Display employee details
        // It takes the input but doesn't return any value. So as here we do not need to return anything just to display we are using consumer
        Consumer<Employee> displayEmployee =
                emp -> emp.display();

        System.out.println("\nAll employee details:");

        employees.forEach(displayEmployee);


        // 5. Supplier: Supply a default employee name
        //A Supplier does not accept any input but returns a value.
        Supplier<String> defaultName =
                () -> "Default Employee";

        Employee defaultEmployee =
                new Employee(106, defaultName.get(), 25000);

        employees.add(defaultEmployee);

        System.out.println("\nDefault employee added:");

        defaultEmployee.display();


        // 6. Method Reference: Display all employee names
        //Method reference is a shorter way of writing certain lambda expressions
        System.out.println("\nAll employee names using Method Reference:");

        employees.stream()
                .map(Employee::getName)
                .forEach(System.out::println);
    }
}