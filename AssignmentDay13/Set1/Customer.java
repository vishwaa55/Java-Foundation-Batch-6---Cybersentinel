package AssignmentDay13.Set1;

interface VerifiedCustomer {}

class Customer implements VerifiedCustomer {

    private String name;
    private String email;
    private String phone;

    public Customer(String name, String email, String phone) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        if (email == null || email.isBlank() || !email.contains("@")) {
        throw new IllegalArgumentException("Invalid email");
        }

        if (phone == null || phone.isBlank()) {
            throw new IllegalArgumentException("Phone cannot be empty");
        }

        this.name = name.trim();
        this.email = email.trim().toLowerCase();
        this.phone = phone.trim();
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Customer)) {
            return false;
        }

        Customer other = (Customer) obj;

        return this.email.equals(other.email);
    }

    @Override
    public int hashCode() {
        return email.hashCode();
    }

    @Override
    public String toString() {
        return "Customer{name='" + name +
                "', email='" + email +
                "', phone='" + phone + "'}";
    }
}


record CustomerRecord(String name, String email, String phone) {

    CustomerRecord {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }

        name = name.trim();
        email = email.trim().toLowerCase();
        phone = phone.trim();
    }
}

