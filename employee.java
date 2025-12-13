
// Employee class
class Employee {
    String name;
    Position position;

    Employee(String name, Position position) {
        this.name = name;
        this.position = position;
    }

    void displayEmployee() {
        System.out.println("Employee Name: " + name);
        position.displayPosition();
    }
}


