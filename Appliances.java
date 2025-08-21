
abstract class Appliance {
    abstract void turnOn();      //method  with no parameter create gareko
    abstract void turnOff(); //same
}

// Subclass for Fan
class Fan extends Appliance {
    void turnOn() {
        System.out.println("Fan is turned on.");
    }
    void turnOff() {
        System.out.println("Fan is turned off.");
    }
}

// Subclass for Light
class Light extends Appliance {
    void turnOn() {
        System.out.println("Light is turned on.");
    }
    void turnOff() {
        System.out.println("Light is turned off.");
    }
}


public class Appliances{
    public static void main(String[] args) {
        Appliance f= new Fan();
        Appliance l = new Light();
            f.turnOn();
            f.turnOff();
            l.turnOff();
            l.turnOn();
        }
    }

