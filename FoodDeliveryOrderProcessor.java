import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

// Represents a single item in an order.
class OrderItem {
    private final String name;
    private final int quantity;
    private final double unitPrice;

    public OrderItem(String name, int quantity, double unitPrice) {
        this.name = name;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }
}

// Stores order information.
class FoodOrder {
    private final String orderId;
    private final String customerName;
    private final List<OrderItem> items;

    public FoodOrder(String orderId, String customerName, List<OrderItem> items) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.items = items == null ? null : Collections.unmodifiableList(new ArrayList<>(items));
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<OrderItem> getItems() {
        return items;
    }
}

// Responsibility: validate order data.
class OrderValidator {

    public void validate(FoodOrder order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }

        if (isBlank(order.getOrderId())) {
            throw new IllegalArgumentException("Order ID is required");
        }

        if (isBlank(order.getCustomerName())) {
            throw new IllegalArgumentException("Customer name is required");
        }

        List<OrderItem> items = order.getItems();

        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one item");
        }

        for (OrderItem item : items) {
            if (item == null) {
                throw new IllegalArgumentException("Order item cannot be null");
            }

            if (isBlank(item.getName())) {
                throw new IllegalArgumentException("Item name is required");
            }

            if (item.getQuantity() <= 0) {
                throw new IllegalArgumentException("Quantity must be greater than zero");
            }

            if (!Double.isFinite(item.getUnitPrice()) || item.getUnitPrice() < 0) {
                throw new IllegalArgumentException("Unit price must be finite and non-negative");
            }
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}

// Holds the calculated billing details.
class Bill {
    private final double subtotal;
    private final double discount;
    private final double deliveryFee;
    private final double total;

    public Bill(double subtotal, double discount, double deliveryFee, double total) {
        this.subtotal = subtotal;
        this.discount = discount;
        this.deliveryFee = deliveryFee;
        this.total = total;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getDiscount() {
        return discount;
    }

    public double getDeliveryFee() {
        return deliveryFee;
    }

    public double getTotal() {
        return total;
    }
}

// Responsibility: calculate prices and discounts.
class BillCalculator {
    private static final double DISCOUNT_THRESHOLD = 1000.0;
    private static final double DISCOUNT_RATE = 0.10;
    private static final double FREE_DELIVERY_THRESHOLD = 500.0;
    private static final double DELIVERY_FEE = 40.0;

    public Bill calculate(FoodOrder order) {
        double subtotal = 0.0;

        for (OrderItem item : order.getItems()) {
            subtotal += item.getQuantity() * item.getUnitPrice();
        }

        double discount = subtotal >= DISCOUNT_THRESHOLD
                ? subtotal * DISCOUNT_RATE
                : 0.0;

        double deliveryFee = subtotal >= FREE_DELIVERY_THRESHOLD
                ? 0.0
                : DELIVERY_FEE;

        double total = subtotal - discount + deliveryFee;

        return new Bill(
                roundMoney(subtotal),
                roundMoney(discount),
                roundMoney(deliveryFee),
                roundMoney(total));
    }

    private double roundMoney(double amount) {
        return Math.round(amount * 100.0) / 100.0;
    }
}

// Responsibility: generate the order receipt.
class ReceiptGenerator {

    public String generate(FoodOrder order, Bill bill) {
        StringBuilder receipt = new StringBuilder();

        receipt.append("===== FOOD ORDER RECEIPT =====\n");
        receipt.append("Order ID: ").append(order.getOrderId()).append("\n");
        receipt.append("Customer: ").append(order.getCustomerName()).append("\n");
        receipt.append("Items:\n");

        for (OrderItem item : order.getItems()) {
            double itemTotal = item.getQuantity() * item.getUnitPrice();

            receipt.append("- ")
                    .append(item.getName())
                    .append(" x ")
                    .append(item.getQuantity())
                    .append(" = ")
                    .append(formatMoney(itemTotal))
                    .append("\n");
        }

        receipt.append("Subtotal: ").append(formatMoney(bill.getSubtotal())).append("\n");
        receipt.append("Discount: ").append(formatMoney(bill.getDiscount())).append("\n");
        receipt.append("Delivery Fee: ").append(formatMoney(bill.getDeliveryFee())).append("\n");
        receipt.append("Total: ").append(formatMoney(bill.getTotal())).append("\n");

        return receipt.toString();
    }

    private String formatMoney(double amount) {
        return String.format(Locale.US, "%.2f", amount);
    }
}

// Responsibility: coordinate the order-processing workflow.
class OrderProcessor {
    private final OrderValidator validator;
    private final BillCalculator calculator;
    private final ReceiptGenerator receiptGenerator;

    public OrderProcessor(OrderValidator validator, BillCalculator calculator, ReceiptGenerator receiptGenerator) {
        if (validator == null || calculator == null || receiptGenerator == null) {
            throw new IllegalArgumentException("Order-processing components cannot be null");
        }

        this.validator = validator;
        this.calculator = calculator;
        this.receiptGenerator = receiptGenerator;
    }

    public String processOrder(FoodOrder order) {
        validator.validate(order);
        Bill bill = calculator.calculate(order);
        return receiptGenerator.generate(order, bill);
    }
}

public class FoodDeliveryOrderProcessor {
    public static void main(String[] args) {
        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem("Burger", 2, 150.0));
        items.add(new OrderItem("Pizza", 1, 800.0));

        FoodOrder order = new FoodOrder("ORD101", "Alice", items);

        OrderProcessor processor = new OrderProcessor(
                new OrderValidator(),
                new BillCalculator(),
                new ReceiptGenerator());

        System.out.println(processor.processOrder(order));
    }
}


