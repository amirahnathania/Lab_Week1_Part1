// Contoh Encapsulation
class Student {
    private String name; // data tersembunyi

    public void setName(String name) { // setter
        this.name = name;
    }

    public String getName() { // getter
        return name;
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        Student s = new Student();
        s.setName("Andi");
        System.out.println("Student name: " + s.getName());
    }
}
