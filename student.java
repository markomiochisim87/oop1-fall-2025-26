
// Student class
class Student {
    String name;
    Contact contact;

    Student(String name, Contact contact) {
        this.name = name;
        this.contact = contact;
    }

    void displayStudent() {
        System.out.println("Student Name: " + name);
        contact.displayContact();
    }
}

