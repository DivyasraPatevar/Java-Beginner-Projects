// Abstract Class - can have state (fields)
abstract class AnimalAbstract {
    String name; // State
    
    AnimalAbstract(String name) {
        this.name = name;
    }
    
    abstract void makeSound(); // Abstract method
    
    void sleep() { // Concrete method
        System.out.println(name + " is sleeping");
    }
}

// Interface - only method signatures and constants
interface AnimalInterface {
    // Constants (public static final by default)
    int LEGS = 4;
    
    // Abstract methods (public abstract by default)
    void makeSound();
    
    // Default method (Java 8+)
    default void sleep() {
        System.out.println("Sleeping...");
    }
    
    // Static method (Java 8+)
    static void info() {
        System.out.println("Animal interface");
    }
}

// Multiple inheritance through interfaces
class Dog implements AnimalInterface {
    String name;
    
    Dog(String name) {
        this.name = name;
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " says: Woof!");
    }
    
    @Override
    public void sleep() {
        System.out.println(name + " is sleeping in its bed");
    }
}

public class InterfaceVsAbstract {
    public static void main(String[] args) {
        Dog dog = new Dog("Tommy");
        dog.makeSound();
        dog.sleep();
        System.out.println("Legs: " + AnimalInterface.LEGS);
        AnimalInterface.info();
    }
}