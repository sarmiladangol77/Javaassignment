abstract class Transport {
    protected double distance;
    protected double fare;

    public Transport(double distance) {
        this.distance = distance;
    }

    public abstract void calculateFare();

    // Adding  a public getter method to access the fare
    public double getFare() {
        return fare;
    }
}

// Subclasses
class Bus extends Transport {
    public Bus(double distance) {
        super(distance);
    }


    public void calculateFare() {
        fare = distance * 1.5; // Example rate
    }
}

class Train extends Transport {
    public Train(double distance) {
        super(distance);
    }


    public void calculateFare() {
        fare = distance * 2.0; // Example rate
    }
}

class Taxi extends Transport {
    public Taxi(double distance) {
        super(distance);
    }

    @Override
    public void calculateFare() {
        fare = distance * 3.0; // Example rate
    }
}

public class TransportSystem {
    public static void main(String[] args) {
        Transport bus = new Bus(2);
        bus.calculateFare();
        System.out.println("Bus fare for " + bus.distance + "km: Rs" + bus.getFare());

        Transport train = new Train(30);
        train.calculateFare();
        System.out.println("Train fare for " + train.distance + "km: Rs" + train.getFare());

        Transport taxi = new Taxi(20);
        taxi.calculateFare();
        System.out.println("Taxi fare for " + taxi.distance + "km: Rs" + taxi.getFare());
    }
}