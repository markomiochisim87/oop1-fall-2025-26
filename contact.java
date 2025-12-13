// Contact class
class Contact {
    String phone;
    String email;

    Contact(String phone, String email) {
        this.phone = phone;
        this.email = email;
    }

    void displayContact() {
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
    }
}

