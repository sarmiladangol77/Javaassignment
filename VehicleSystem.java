

abstract class Vehicle {
    protected double speed;

    public Vehicle(double speed) {
this.speed = speed;    }

    public void setSpeed(double speed) {
        if (speed < 0) {
            throw new IllegalArgumentException("Invalid speed");
        }
        this.speed = speed;
    }

public double getSpeed() {
    return this.speed;
}
}
class Car extends Vehicle {
    public Car(double speed) {
        super(speed);
    }
}

class Bike extends Vehicle {
    public Bike(double speed) {
        super(speed);
    }
}
public class VehicleSystem {
    public static void main(String[]args){
        Vehicle car= new Car(20.34);
        Vehicle bike= new Bike (90.77);
        System.out.println("Speed of car : " + car.getSpeed());
        System.out.println("Speed of  bike: " + bike.getSpeed());

    }
}
