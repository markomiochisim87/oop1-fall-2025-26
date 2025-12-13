

// Company class
class Company {
    String companyName;
    Employee[] employees;

    Company(String companyName, Employee[] employees) {
        this.companyName = companyName;
        this.employees = employees;
    }

    void displayCompany() {
        System.out.println("Company: " + companyName);
        for (Employee e : employees) {
            e.displayEmployee();
            System.out.println();
        }
    }
}
