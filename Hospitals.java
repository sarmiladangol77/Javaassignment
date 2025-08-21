
abstract class Person {
    protected String name;

    public Person(String name) {
        this.name = name;
    }

    abstract  String  display();
}


class Doctor extends Person {
    public Doctor(String name) {
        super(name);
    }
     public String display(){
        return name;
    }
}

class Patient extends Person {
    public Patient(String name) {
        super(name);
    }
    public String display(){
        return name;
    }
}

public class Hospitals {
    public static void main(String[]args) {

        Person d = new Doctor("meena Tamang");
        Person p = new Patient("Sara thapa");
        System.out.println("Doctor:" + d.display());

        System.out.println("Patient:" + p.display());
    }
}
