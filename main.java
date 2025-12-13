public class Main {
    public static void main(String[] args) {

        // -------- Task 1 Demo --------
        Contact c1 = new Contact("0123456789", "alice@gmail.com");
        Contact c2 = new Contact("0987654321", "bob@gmail.com");

        Student s1 = new Student("Alice", c1);
        Student s2 = new Student("Bob", c2);

        Student[] students = {s1, s2};
        School school = new School("Green Valley School", students);

        school.displaySchool();
    }
}