// Position class
class Position {
    String title;
    double salary;

    Position(String title, double salary) {
        this.title = title;
        this.salary = salary;
    }

    void displayPosition() {
        System.out.println("Position: " + title);
        System.out.println("Salary: " + salary);
    }
}
