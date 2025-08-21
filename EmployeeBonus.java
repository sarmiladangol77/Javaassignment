abstract class EmployeeBonuses {
    double salary;

    EmployeeBonuses(double salary) {
        this.salary = salary;
    }

    abstract double calculateBonus();
}

// Subclass for PermanentEmployee
class PermanentEmployee extends EmployeeBonuses {
    PermanentEmployee(double salary) {
        super(salary);
    }

    double calculateBonus() {
        return salary * 0.2; // 20% bonus
    }
}

// Subclass for ContractEmployee
class ContractEmployee extends EmployeeBonuses {
    ContractEmployee(double salary) {
        super(salary);
    }

    double calculateBonus() {
        return salary * 0.1; // 10% bonus
    }
}

// Main class
public class EmployeeBonus {
    public static void main(String[] args) {
        EmployeeBonuses[] employees = { new PermanentEmployee(50000), new ContractEmployee(30000) };  //array declare gareko

        for (EmployeeBonuses employee : employees)  //array ko loop initalize gareko(1st ko class name 2-objectname 3- array name)
        {
            System.out.println("Bonus: $" + employee.calculateBonus());
        }
    }
}

