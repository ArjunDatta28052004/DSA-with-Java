// Abstraction can be achieved by:
//1. Abstract Classes
//2. Interfaces

// abstract class
abstract class Animal{
    abstract void walk();
    public void eat(){
        System.out.println("Your animal eats");
    }

    public Animal() {
        System.out.println("Creating an Animal...");
    }
    
}
class Horse extends Animal{
    public void walk(){
        System.out.println("Walks on 4 legs");
    }
    Horse(){
        System.out.println("Created a horse..");
    }
}
class Chicken extends Animal{
    public void walk(){
        System.out.println("Walks on 2 legs");
    }
}
// interfaces
interface Insects{
    void walks();
}
interface Carnivores{
    void eats();
}
class Bug implements Insects, Carnivores{
    public void walks(){
        System.out.println("Walks on 8 legs");
    }
    public void eats(){
        System.out.println("The bug is eating");
    }
}

public class Abstraction{
    public static void main(String[] args) {
        Horse horse = new Horse();
        horse.walk();
        horse.eat();
        // Animal animal = new Animal(); // cannot be instanciated
        // animal.walk(); // runtime error
        Bug b = new Bug();
        b.eats();
        b.walks();

    }

}