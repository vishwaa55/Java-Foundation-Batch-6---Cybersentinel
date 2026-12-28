package AssignmentDay15.Set1;

import java.time.LocalDate;

class Order {
    private int orderId;
    private String customerName;
    private double amount;
    private String pincode;
    private int stock;
    private LocalDate couponExpiry;
    private String paymentMode;

    public Order(
            int orderId,
            String customerName,
            double amount,
            String pincode,
            int stock,
            LocalDate couponExpiry,
            String paymentMode
    ) {
        if (orderId <= 0) {
            throw new IllegalArgumentException("Invalid order ID");
        }

        if (customerName == null || customerName.isBlank()) {
        throw new IllegalArgumentException("Customer name required");
        }

        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }

        if (stock < 0) {
            throw new IllegalArgumentException("Stock cannot be negative");
        }

        if (couponExpiry == null) {
            throw new IllegalArgumentException("Coupon expiry date required");
        }

        if (paymentMode == null || paymentMode.isBlank()) {
            throw new IllegalArgumentException("Payment mode required");
        }
        this.orderId = orderId;
        this.customerName = customerName.strip();
        this.amount = amount;
        this.pincode = pincode;
        this.stock = stock;
        this.couponExpiry = couponExpiry;
        this.paymentMode = paymentMode.strip().toUpperCase();
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getAmount(){
        return amount;
    }

    public String getPincode() {
        return pincode;
    }

    public int getStock() {
        return stock;
    }

    public LocalDate getCouponExpiry(){
        return couponExpiry;
    }

    public String getPaymentMode(){
        return paymentMode;
    }

    @Override
    public String toString() {

        return String.format(
                "Order ID: %d | Customer: %-10s | Amount: %.2f",
                orderId,customerName,amount);
    }
}
