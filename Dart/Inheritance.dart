// Contoh Inheritance
class Animal {
  void eat() {
    print("Animal is eating...");
  }
}

class Cat extends Animal {
  void meow() {
    print("Meow meow!");
  }
}

void main() {
  var c = Cat();
  c.eat();  // diwarisi dari Animal
  c.meow(); // milik Cat sendiri
}
