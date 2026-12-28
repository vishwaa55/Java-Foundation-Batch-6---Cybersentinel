package AssignmentDay15.Set1;

import java.util.*;
import java.time.LocalDate;
import java.util.function.*;

public class Main {
    public static void main(String[] args) {

        try {
            // Sample data: 10 orders

            LocalDate today = LocalDate.now();

            List<Order> orders = Arrays.asList(

                    new Order(101, "Asha", 6000, "600001",
                            10, today.plusDays(10), "UPI"),

                    new Order(102, "Rahul", 3000, "600002",
                            5, today.plusDays(5), "CARD"),

                    new Order(103, "Priya", 0, "600003",
                            8, today.plusDays(10), "UPI"),

                    new Order(104, "Arun", 4500, "123",
                            5, today.plusDays(10), "COD"),

                    new Order(105, "Meena", 2500, "600005",
                            0, today.plusDays(10), "CARD"),

                    new Order(106, "Kiran", 7000, "600006",
                            4, today.minusDays(2), "UPI"),

                    new Order(107, "Vijay", 5500, "600007",
                            6, today.plusDays(10), "CASH"),

                    new Order(108, "Divya", 1500, "600008",
                            3, today.plusDays(10), "COD"),

                    new Order(109, "Naveen", 8000, "600009",
                            0, today.plusDays(10), "CARD"),

                    new Order(110, "Anu", 4000, "600010",
                            2, today.plusDays(10), "UPI")
            );


            OrderService service = new OrderService(orders);
            System.out.println(" ALL ORDERS:");
            orders.forEach(System.out::println);

            System.out.println("\n VALID ORDERS: ");
            List<Order> validOrders = service.getValidOrders();
            validOrders.forEach(System.out::println);
            System.out.println("Valid order count: " + validOrders.size());

            System.out.println("\n PRIORITY ORDERS: ");

            service.getPriorityOrders().forEach(System.out::println);
            System.out.println("\n OUT OF STOCK ORDERS ");
            service.getOutOfStockOrders().forEach(System.out::println);

            System.out.println("\n PAYMENT CALCULATION ");
            Function<Order, Double> getAmount = order -> order.getAmount();
            UnaryOperator<Double> applyDiscount =amount -> amount * 0.90;

            BiFunction<Double, Double, Double> calculateTax =(amount, taxRate) -> amount * taxRate;
            double taxRate = 0.18;
            for (Order order : validOrders) {

                double originalAmount = getAmount.apply(order);
                double discountedAmount =applyDiscount.apply(originalAmount);
                double tax = calculateTax.apply(discountedAmount,taxRate);
                double payableAmount = discountedAmount + tax;

                System.out.println("\nOrder ID: " + order.getOrderId());
                System.out.printf( "Original Amount: %.2f%n", originalAmount);
                System.out.printf("After Discount: %.2f%n", discountedAmount);
                System.out.printf("Tax (18%%): %.2f%n", tax);
                System.out.printf("Final Payable: %.2f%n", payableAmount
                );
            }

            System.out.println("\n OPTIONAL DEMONSTRATION: ");

            service.findOrderById(101)
                    .map(Order::getCustomerName)
                    .ifPresent(name ->System.out.println("Customer: " + name));

            Order order = service.findOrderById(999).orElse(null);

            System.out.println("Order using orElse: " + order);
            try {
                Order foundOrder = service.findOrderById(999)
                        .orElseThrow(() ->new NoSuchElementException("Order not found"));

                System.out.println(foundOrder);

            } 
            catch (NoSuchElementException e) {
                System.out.println(e.getMessage());
            }
            System.out.println("\n ANONYMOUS CLASS VS LAMBDA:");

            Predicate<Order> highValueAnonymous =
                    new Predicate<Order>() {
                        @Override
                        public boolean test(Order order) {
                            return order.getAmount() > 5000;
                        }
                    };
            Predicate<Order> highValueLambda =
                    ord -> ord.getAmount() > 5000;


            System.out.println("Anonymous class result:");
            orders.stream()
                    .filter(highValueAnonymous)
                    .forEach(ord ->System.out.println(ord.getOrderId()));


            System.out.println("Lambda result:");
            orders.stream()
                    .filter(highValueLambda)
                    .forEach(ord ->System.out.println(ord.getOrderId()));

            int minimumAmount = 4000;
            Predicate<Order> minimumAmountRule =ord -> ord.getAmount() > minimumAmount;

            System.out.println(
                    "\nOrders above " + minimumAmount + ":"
            );
            orders.stream().filter(minimumAmountRule).forEach(System.out::println);

        } 
        catch (IllegalArgumentException e) {
            System.out.println("Input error: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }
}
