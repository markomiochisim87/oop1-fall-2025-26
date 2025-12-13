
// School class
class School {
    String schoolName;
    Student[] students;

    School(String schoolName, Student[] students) {
        this.schoolName = schoolName;
        this.students = students;
    }

    void displaySchool() {
        System.out.println("School: " + schoolName);
        for (Student s : students) {
            s.displayStudent();
            System.out.println();
        }
    }
}
