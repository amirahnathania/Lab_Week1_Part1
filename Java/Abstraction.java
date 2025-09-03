// Contoh Abstraction
abstract class Animal {
    abstract void sound();  // method abstract
}

class Dog extends Animal {
    void sound() {
        System.out.println("Woof woof!");
    }
}

public class Abstraction {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.sound();
    }
}
