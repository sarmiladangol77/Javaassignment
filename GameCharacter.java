abstract class Character {
    protected int health;
    protected String weaponType;

    public abstract void attack();

    // A constructor to set initial values
    public Character(int health, String weaponType) {
        this.health = health;
        this.weaponType = weaponType;
    }
}


class Warrior extends Character {
    public Warrior(int health, String weaponType) {
        super(health, weaponType);
    }


    public void attack() {
        System.out.println("Warrior attacks with a " + weaponType + " for " + (health / 5) + " damage!");
    }
}

class Mage extends Character {
    public Mage(int health, String weaponType) {
        super(health, weaponType);
    }


    public void attack() {
        System.out.println("Mage casts a spell with a " + weaponType + " for " + (health / 2) + " damage!");
    }
}

class Archer extends Character {
    public Archer(int health, String weaponType) {
        super(health, weaponType);
    }

    @Override
    public void attack() {
        System.out.println("Archer shoots an arrow with a " + weaponType + " for " + (health / 3) + " damage!");
    }
}

public class GameCharacter {
    public static void main(String[] args) {
        // Creating objects of the subclasses

        Character warrior = new Warrior(100, "sword");
        Character mage = new Mage(80, "staff");
        Character archer = new Archer(90, "bow");

        // Call the attack() method for each character

        warrior.attack();
        mage.attack();
        archer.attack();
    }
}