
// abstract class and subclasses
abstract class InsurancePolicy {
    protected double premium;

    public abstract void calculatePremium();

    // Adding a public getter method to access the premium
    public double getPremium() {
        return premium;
    }
}

class HealthInsurance extends InsurancePolicy {

    public void calculatePremium() {
        premium = 500;
    }
}

class LifeInsurance extends InsurancePolicy {

    public void calculatePremium() {
        premium = 1000;
    }
}

class TravelInsurance extends InsurancePolicy {
    @Override
    public void calculatePremium() {
        premium = 300;
    }
}

public class Insurances {
    public static void main(String[] args) {
        // Creating an object of HealthInsurance
        InsurancePolicy healthPolicy = new HealthInsurance();
        healthPolicy.calculatePremium();
        System.out.println("Health Insurance Premium: $" + healthPolicy.getPremium());

        // Creating an object of LifeInsurance
        InsurancePolicy lifePolicy = new LifeInsurance();
        lifePolicy.calculatePremium();
        System.out.println("Life Insurance Premium: $" + lifePolicy.getPremium());

        // Creating an object of TravelInsurance
        InsurancePolicy travelPolicy = new TravelInsurance();
        travelPolicy.calculatePremium();
        System.out.println("Travel Insurance Premium: $" + travelPolicy.getPremium());
    }
}