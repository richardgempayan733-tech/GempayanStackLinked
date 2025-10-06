/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gempayanstacklinked;;

/**
 *
 * @author User
 */
   public class Employee {
    private String employeeId;
    private String name;
    private double salary;

    public Employee(String employeeId, String name, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void displayEmployeeInfo() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.printf("Salary: $%,.2f%n", salary); // Format salary with commas and 2 decimal places
    }

    public static void main(String[] args) {
        Employee employee1 = new Employee("E12345", "John Doe", 60000.00);
        Employee employee2 = new Employee("E67890", "Jane Smith", 75000.00);

        employee1.displayEmployeeInfo();
        System.out.println("--------------------");
        employee2.displayEmployeeInfo();
    }
}
    
