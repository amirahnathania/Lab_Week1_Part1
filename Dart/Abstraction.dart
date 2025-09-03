// Contoh Abstraction dengan abstract class
abstract class Animal {
  void sound(); // method abstract
}

class Dog extends Animal {
  @override
  void sound() {
    print("Woof woof!");
  }
}

void main() {
  Animal a = Dog();
  a.sound();
}
