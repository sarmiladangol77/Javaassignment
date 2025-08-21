abstract class Calculator {
    // declaring  the abstract method directly in the class
    public abstract double total();

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return a / b;
    }
}

// Create a concrete class that extends Calculator
class SimpleCalculator extends Calculator {
    private double result;

    // A constructor to set an initial value
    public SimpleCalculator(double initialValue) {
        this.result = initialValue;
    }

    // implement all abstract methods from the superclass

    public double total() {
        return result;
    }


    public void performAddition(double a, double b) {
        this.result = add(a, b);
    }
}

public class Calculators {
    public static void main(String[] args) {

        SimpleCalculator myCalculator = new SimpleCalculator(0);

        // Using  the methods
        myCalculator.performAddition(40.90, 35.00);


        System.out.println("The total is: " + myCalculator.total());
    }
}
