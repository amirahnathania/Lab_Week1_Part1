// Contoh Encapsulation
class Student {
  String _name = ""; // private (diawali dengan _)

  void setName(String name) {
    _name = name;
  }

  String getName() {
    return _name;
  }
}

void main() {
  var s = Student();
  s.setName("Andi");
  print("Student name: ${s.getName()}");
}
