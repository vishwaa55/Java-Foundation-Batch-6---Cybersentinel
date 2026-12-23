

enum VehicleType {
    CAR(2500),
    BIKE(800),
    VAN(4000);

    private double dailyRate;

    VehicleType(double dailyRate) {
        this.dailyRate = dailyRate;
    }

    public double getDailyRate() {
        return dailyRate;
    }
}

interface Insurable {
    double calculateInsurance(int days);
}


class Customer {

    private String name;
    private String customerId;

    public Customer(String name, String customerId) {

        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Customer name should not be empty.");

        if (customerId == null || customerId.isBlank())
            throw new IllegalArgumentException("Customer ID should not be empty.");

        this.name = name;
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public String getCustomerId() {
        return customerId;
    }
}

class Rental {

    private Vehicle vehicle;
    private Customer customer;
    private int rentalDays;
    private int lateDays;

    public Rental(Vehicle vehicle, Customer customer,
                  int rentalDays, int lateDays) {

        if (vehicle == null || customer == null)
            throw new IllegalArgumentException("Vehicle and customer are required.");

        if (rentalDays <= 0 || lateDays < 0)
            throw new IllegalArgumentException("Invalid rental duration.");

        this.vehicle = vehicle;
        this.customer = customer;
        this.rentalDays = rentalDays;
        this.lateDays = lateDays;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public double calculateRentalAmount() {
        return (vehicle.getDailyRate() * rentalDays)+ vehicle.lateFee(lateDays);
    }
}

class Billing {

    public static String generateBill(Rental rental) {

        double rentalAmount = rental.calculateRentalAmount();

        double insurance = 0;

        if (rental.getVehicle() instanceof Insurable) {
            insurance = ((Insurable) rental.getVehicle())
                    .calculateInsurance(rental.getRentalDays());
        }

        double total = rentalAmount + insurance;

        return "\nCustomer: " + rental.getCustomer().getName()
                + "\nVehicle: " + rental.getVehicle().getType()
                + "\nRegistration: " + rental.getVehicle().getRegNum()
                + "\nRental Amount: Rs." + rentalAmount
                + "\nInsurance: Rs." + insurance
                + "\nTotal Bill: Rs." + total;
    }
}

public class Main {

    public static void main(String[] args) {

        Customer customer = new Customer("Arun", "C101");

        Rental[] rentals = {
            new Rental(new Car("TN01AB1234"), customer, 3, 1),
            new Rental(new Bike("TN02CD5678"), customer, 2, 0),
            new Rental(new Van("TN03EF9012"), customer, 4, 2)
        };

        for (Rental rental : rentals) {
            System.out.println(Billing.generateBill(rental));
        }
    }
}

