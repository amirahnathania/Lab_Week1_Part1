// Contoh Polymorphism
class Shape {
  void draw() {
    print("Drawing a shape...");
  }
}

class Circle extends Shape {
  @override
  void draw() {
    print("Drawing a circle...");
  }
}

void main() {
  Shape s1 = Shape();
  Shape s2 = Circle();

  s1.draw();
  s2.draw();
}
