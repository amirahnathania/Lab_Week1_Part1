// Contoh Class & Object
class Car {
    String brand;

    void drive() {
        System.out.println(brand + " is driving...");
    }
}

public class ClassAndObject {
    public static void main(String[] args) {
        Car c = new Car();  // buat object
        c.brand = "Toyota";
        c.drive();
    }
}
