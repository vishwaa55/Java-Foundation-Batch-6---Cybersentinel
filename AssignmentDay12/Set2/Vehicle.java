
abstract class Vehicle {

    private String regNum;
    private VehicleType type;

    public Vehicle(String regNum, VehicleType type) {

        if (regNum == null ||
                !regNum.matches("[A-Z]{2}[0-9]{2}[A-Z]{1,2}[0-9]{4}")) {
            throw new IllegalArgumentException("Invalid registration number.");
        }

        if (type == null) {
            throw new IllegalArgumentException("Vehicle type cannot be null.");
        }

        this.regNum = regNum;
        this.type = type;
    }

    public String getRegNum() {
        return regNum;
    }

    public VehicleType getType() {
        return type;
    }

    public double getDailyRate() {
        return type.getDailyRate();
    }

    public abstract double lateFee(int days);
}

class Car extends Vehicle implements Insurable {

    public Car(String regNum) {
        super(regNum, VehicleType.CAR);
    }

    @Override
    public double lateFee(int days) {
        if (days < 0)
            throw new IllegalArgumentException("Invalid late days.");

        return days * 500;
    }

    @Override
    public double calculateInsurance(int days) {
        return days * 100;
    }
}

class Bike extends Vehicle implements Insurable {

    public Bike(String regNum) {
        super(regNum, VehicleType.BIKE);
    }

    @Override
    public double lateFee(int days) {
        if (days < 0)
            throw new IllegalArgumentException("Invalid late days.");

        return days * 200;
    }

    @Override
    public double calculateInsurance(int days) {
        return days * 150;
    }
}

class Van extends Vehicle implements Insurable {

    public Van(String regNum) {
        super(regNum, VehicleType.VAN);
    }

    @Override
    public double lateFee(int days) {
        if (days < 0)
            throw new IllegalArgumentException("Invalid late days.");

        return days * 800;
    }

    @Override
    public double calculateInsurance(int days) {
        return days * 150;
    }
}