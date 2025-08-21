abstract class Loan {
    protected double loanAmount; //only method create gareko xa no method
    protected double interestRate;

    public Loan(double loanAmount, double interestRate) {
        if (loanAmount <= 0) {
            throw new IllegalArgumentException("Loan amount must be positive");
        }
        this.loanAmount = loanAmount;
        this.interestRate = interestRate;
    }

    public abstract double calculateInterest();
}

class HomeLoan extends Loan {
    public HomeLoan(double loanAmount, double interestRate) {
        super(loanAmount, interestRate);
    }

    @Override
    public double calculateInterest() {
        return loanAmount * interestRate / 100;
    }
}

class CarLoan extends Loan {
    public CarLoan(double loanAmount, double interestRate) {
        super(loanAmount, interestRate);
    }

    @Override
    public double calculateInterest() {
        return loanAmount * interestRate / 100;
    }
}

class EducationLoan extends Loan {
    public EducationLoan(double loanAmount, double interestRate) {
        super(loanAmount, interestRate);
    }


    public double calculateInterest() {
        return loanAmount * interestRate / 100;
    }
}
public class  Loans{
    public static void main(String[]args){
        Loan cl=new CarLoan (2000000.000,2);
        Loan hl=new HomeLoan (456777.000,4);
        Loan el=new EducationLoan (25000.000,3);

        System.out.println("Car loan is " + cl.calculateInterest()); //mathi sout (dispaly) garako xaina tesaile yaha sout gareko
        System.out.println("Education loan is  "  + el.calculateInterest());
        System.out.println("Home loan is  " + hl.calculateInterest());




    }
}