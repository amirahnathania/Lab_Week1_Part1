// Contoh Polymorphism
class Shape {
    void draw() {
        System.out.println("Drawing a shape...");
    }
}

class Circle extends Shape {
    void draw() {
        System.out.println("Drawing a circle...");
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        Shape s1 = new Shape();
        Shape s2 = new Circle();

        s1.draw(); // shape
        s2.draw(); // circle
    }
}
