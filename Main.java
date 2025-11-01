//abstract class

import java.util.ArrayList;

abstract class Employee {

    private String name;
    private int id;

    // constructor
    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // getters
    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    // abstract method -> without implementation / body
    public abstract double calculateSalary();

    // polymorphism -> same method name with different functionality
    @Override
    public String toString() {
        return "Employee [name = " + name + " ,Id = " + id + " ,Salary = " + calculateSalary() + "]";
    }
}

class FullTimeEmployee extends Employee {

    private double monthlySalary;

    public FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(String name, int id, int hoursWorked, double hourlyRate) {
        super(name, id);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}

class PayrollSystem {
    private ArrayList<Employee> employList;

    public PayrollSystem() {
        employList = new ArrayList<>();
    }

    // add employee
    public void addEmployee(Employee employee) {
        employList.add(employee);
    }

    // remove -> using id
    public void removeEmployee(int id) {
        Employee employeeToRemove = null;
        // for each loop [Auto increament and stoping condn]
        for (Employee employee : employList) {
            if (employee.getId() == id) {
                employeeToRemove = employee;
                break;
            }
        }
        if (employeeToRemove != null) {
            employList.remove(employeeToRemove);
        } else {
            System.out.println("Employee is not in Database");
        }
    }

    // Display employee
    public void displayEmployees() {
        for (Employee employee : employList) {
            System.out.println(employee);
        }
    }
}

public class Main {

    public static void main(String[] args) {
        PayrollSystem payrollSystem = new PayrollSystem();
        // examples:-
        FullTimeEmployee emp1 = new FullTimeEmployee("Aman", 1, 70000);
        PartTimeEmployee emp2 = new PartTimeEmployee("Alok", 2, 5, 100);
        payrollSystem.addEmployee(emp1);
        payrollSystem.addEmployee(emp2);
        System.out.println("Initail Details: ");
        payrollSystem.displayEmployees();
        System.out.println("Rmoving Employee");
        payrollSystem.removeEmployee(1);
        System.out.println("After removing 1st emp");
        payrollSystem.displayEmployees();
    }
}