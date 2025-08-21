
abstract class TaxPayer {
    protected double income;

    // Constructor
    public TaxPayer(double income) {
        if (income < 0) {
            throw new IllegalArgumentException("Income cannot be negative.");
        }
        this.income = income;
    }

    // Abstract method to calculate tax
    public abstract double calculateTax();
}

// Class for Individual TaxPayer
class Individual extends TaxPayer {
    public Individual(double income) {
        super(income);
    }

    @Override
    public double calculateTax() {
        return income * 0.1;
    }
}

// Class for Freelance TaxPayer
class Freelancer extends TaxPayer {
    public Freelancer(double income) {
        super(income);
    }

    @Override
    public double calculateTax() {
        return income * 0.15;
    }
}

// Class for Business TaxPayer
class Business extends TaxPayer {
    public Business(double income) {
        super(income);
    }

    @Override
    public double calculateTax() {
        return income * 0.2; //
    }
}

// Main class to test the Tax Calculation System
public class TaxSystem {
    public static void main(String[] args) {
        try {
            TaxPayer individual = new Individual(50000);
            System.out.println("Individual Tax: Rs." + individual.calculateTax());

            TaxPayer freelancer = new Freelancer(30000);
            System.out.println("Freelancer Tax: Rs." + freelancer.calculateTax());

            TaxPayer business = new Business(100000);
            System.out.println("Business Tax: Rs." + business.calculateTax());

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}