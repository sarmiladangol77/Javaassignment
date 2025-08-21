

abstract class Employee {
    protected String name;
    protected double salary;

    public Employee(String name, double salary) {
        this.name = name;
        setSalary(salary);
    }

    public abstract double calculateSalary();

    public void setSalary(double salary) {
        if (salary < 0) {
            throw new IllegalArgumentException("Invalid salary");
        }
        this.salary = salary;
    }
}

class Manager extends Employee {
    public Manager(String name, double salary) {
        super(name, salary);
    }

    @Override
    public double calculateSalary() {
        return salary;
    }
}

class Developer extends Employee {
    public Developer(String name, double salary) {
        super(name, salary);
    }


    public double calculateSalary() {
        return salary * 1.1; // Bonus for developers
    }
}

public class EmployeSystem {
    public static void main(String[]args){
        Employee  d = new Developer("ella",60000);
        Employee m = new Manager("Shyam", 3000);

        System.out.println("Developer's salary: " + d.calculateSalary());
        System.out.println("Manager's salary: " + m.calculateSalary());    }
}
