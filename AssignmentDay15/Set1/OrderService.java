package AssignmentDay15.Set1;

import java.util.*;
import java.util.function.Predicate;

class OrderService {

    private List<Order> orders;
    public OrderService(List<Order> orders) {
        this.orders = new ArrayList<>(orders);
    }

    Predicate<Order> validAmount =order -> order.getAmount() > 0;

    Predicate<Order> validPincode = order -> order.getPincode() != null
            && order.getPincode().matches("\\d{6}");
    Predicate<Order> stockAvailable = order -> order.getStock() > 0;
    Predicate<Order> couponNotExpired =
            order -> !order.getCouponExpiry().isBefore(java.time.LocalDate.now());

    Predicate<Order> paymentModeAllowed =
            order -> order.getPaymentMode().equals("UPI")
                || order.getPaymentMode().equals("CARD")
                || order.getPaymentMode().equals("COD");

    Predicate<Order> validOrder =
        validAmount.and(validPincode).and(stockAvailable)
            .and(couponNotExpired).and(paymentModeAllowed);

    Predicate<Order> priorityOrder = order ->order.getAmount() >= 5000;

    Predicate<Order> fastTrackOrder =
            priorityOrder.or(
                    order-> order.getPaymentMode().equals("UPI"));

    Predicate<Order> outOfStock = stockAvailable.negate();

    public List<Order> getValidOrders() {

        return orders.stream().filter(validOrder).toList();
    }

    public List<Order> getPriorityOrders() {

        return orders.stream().filter(fastTrackOrder).toList();
    }

    public List<Order> getOutOfStockOrders() {

        return orders.stream().filter(outOfStock).toList();
    }

    public Optional<Order> findOrderById(int orderId) {
        return orders.stream().filter(order -> order.getOrderId() == orderId).findFirst();
    }
}
