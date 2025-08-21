
abstract class Animal {
    public abstract void makeSound();
}

class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Bark");
    }
}

class Cat extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Meow");
    }
}

class Cow extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Moo");
    }
}
public class Animalss {
    public static void main(String[]args){
        Animal d = new Dog();
    Animal c = new Cat();
    Animal cow= new Cow();


        d.makeSound();
    c.makeSound();
    cow.makeSound();


    }
}
