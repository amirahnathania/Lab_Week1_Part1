// Contoh Class & Object
class Car {
  String brand = "";

  void drive() {
    print("$brand is driving...");
  }
}

void main() {
  var c = Car();
  c.brand = "Toyota";
  c.drive();
}
