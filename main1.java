public class Main {
    public static void main(String[] args) {
Position p1 = new Position("Manager", 50000);
        Position p2 = new Position("Developer", 40000);

        Employee e1 = new Employee("John", p1);
        Employee e2 = new Employee("Emma", p2);

        Employee[] employees = {e1, e2};
        Company company = new Company("TechSoft Ltd.", employees);

        company.displayCompany();
    }
}