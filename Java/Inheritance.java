// Contoh Inheritance
class Animal {
    void eat() {
        System.out.println("Animal is eating...");
    }
}

class Cat extends Animal {
    void meow() {
        System.out.println("Meow meow!");
    }
}

public class Inheritance {
    public static void main(String[] args) {
        Cat c = new Cat();
        c.eat();  // diwarisi dari Animal
        c.meow(); // milik Cat sendiri
    }
}
