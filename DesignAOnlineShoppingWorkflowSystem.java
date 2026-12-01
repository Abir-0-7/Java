import java.util.*;

// ================= ORDER =================
/*
Responsibilities:
- Store order information
*/
class Order {

    /*
    TODO:
    Create encapsulated fields:
    - orderId
    - productName
    - amount
    */
   private String orderId,productName;
   private double amount;

    /*
    TODO:
    Initialize order details
    */
    public Order(String orderId, String productName, double amount) {
        this.orderId=orderId;
        this.productName=productName;
        this.amount=amount;

    }

    /*
    TODO:
    Return order ID
    */
    public String getOrderId() {
        return orderId;
    }

    /*
    TODO:
    Return product name
    */
    public String getProductName() {
        return productName;
    }

    /*
    TODO:
    Return order amount
    */
    public double getAmount() {
        return amount;
    }
}


// ================= PAYMENT METHOD =================
/*
Responsibilities:
- Represent generic payment behavior
*/

/*
TODO:
Complete interface declaration using proper keyword
*/
interface PaymentMethod {

    /*
    TODO:
    Complete method declaration

    - return type should allow no return value
    - method name should be pay
    - parameter datatype should store decimal amount
    - parameter name should be amount
    */
    void pay(double amount);
}


// ================= CREDIT CARD PAYMENT =================
/*
Responsibilities:
- Process credit card payments
*/

/*
TODO:
Complete class declaration:
- use proper keyword for interface implementation
- implement PaymentMethod interface properly
*/
class CreditCardPayment implements PaymentMethod {

    /*
    TODO:
    Complete implementation details:
    - override pay() method properly

    Print exact format:

    Credit Card payment processed: 50000.0
    */
    @Override
    public void pay(double amount) {
        System.out.println("Credit Card payment processed: "+amount);


    }
}


// ================= UPI PAYMENT =================
/*
Responsibilities:
- Process UPI payments
*/

/*
TODO:
Complete class declaration:
- use proper keyword for interface implementation
- implement PaymentMethod interface properly
*/
class UpiPayment implements PaymentMethod {

    /*
    TODO:
    Complete implementation details:
    - override pay() method properly

    Print exact format:

    UPI payment processed: 50000.0
    */
    @Override
    public void pay(double amount) {
        System.out.println("UPI payment processed: "+amount);

    }
}


// ================= NOTIFICATION SENDER =================
/*
Responsibilities:
- Represent generic notification behavior
*/

/*
TODO:
Complete interface declaration using proper keyword
*/
interface NotificationSender {

    /*
    TODO:
    Complete method declaration

    - return type should allow no return value
    - method name should be send
    - parameter datatype should store text data
    - parameter name should be message
    */
    void send(String message);
}


// ================= EMAIL NOTIFICATION =================
/*
Responsibilities:
- Send email notifications
*/

/*
TODO:
Complete class declaration:
- use proper keyword for interface implementation
- implement NotificationSender interface properly
*/
class EmailNotification implements NotificationSender {

    /*
    TODO:
    Complete implementation details:
    - override send() method properly

    Print exact format:

    EMAIL: Order placed successfully
    */
    @Override
    public void send(String message) {
        System.out.println("EMAIL: "+message);

    }
}


// ================= SMS NOTIFICATION =================
/*
Responsibilities:
- Send SMS notifications
*/

/*
TODO:
Complete class declaration:
- use proper keyword for interface implementation
- implement NotificationSender interface properly
*/
class SMSNotification implements NotificationSender {

    /*
    TODO:
    Complete implementation details:
    - override send() method properly

    Print exact format:

    SMS: Order placed successfully
    */
    @Override
    public void send(String message) {
        System.out.println("SMS: "+message);

    }
}


// ================= DELIVERY PARTNER =================
/*
Responsibilities:
- Represent generic delivery behavior
*/

/*
TODO:
Complete interface declaration using proper keyword
*/
interface DeliveryPartner {

    /*
    TODO:
    Complete method declaration

    - return type should allow no return value
    - method name should be deliver
    - parameter datatype should store text data
    - parameter name should be productName
    */
    void deliver(String productName);
}


// ================= BIKE DELIVERY PARTNER =================
/*
Responsibilities:
- Handle bike deliveries
*/

/*
TODO:
Complete class declaration:
- use proper keyword for interface implementation
- implement DeliveryPartner interface properly
*/
class BikeDeliveryPartner implements DeliveryPartner {

    /*
    TODO:
    Complete implementation details:
    - override deliver() method properly

    Print exact format:

    Bike Delivery assigned for: Laptop
    */
    @Override
    public void deliver(String productName) {
        System.out.println("Bike Delivery assigned for: "+productName);

    }
}


// ================= INVOICE GENERATOR =================
/*
Responsibilities:
- Generate invoice summary
*/
class InvoiceGenerator {

    /*
    TODO:
    Generate formatted invoice

    Exact format:

    Order ID: ORD101
    Product: Laptop
    Amount: 50000.0
    */
    public String generateInvoice(Order order) {
        return "Order ID: " +order.getOrderId() +"\nProduct: " +order.getProductName() +"\nAmount: " +order.getAmount();
    }
}


// ================= ORDER SERVICE =================
/*
Responsibilities:
- Coordinate shopping workflow
- Delegate payment processing
- Delegate notification sending
- Delegate delivery assignment
*/
class OrderService {

    /*
    TODO:
    Create encapsulated dependency:
    - InvoiceGenerator invoiceGenerator
    */
   private InvoiceGenerator invoiceGenerator;


    /*
    TODO:
    Initialize InvoiceGenerator dependency
    */
    public OrderService(InvoiceGenerator invoiceGenerator) {
        this.invoiceGenerator=invoiceGenerator;

    }

    /*
    TODO:
    Execute complete order workflow

    Flow:
    1. process payment
    2. send notification
    3. assign delivery
    4. generate invoice
    5. print invoice

    Important:
    - avoid implementation-specific conditions
    - use abstraction and polymorphism
    */
    public void processOrder(Order order,
                             PaymentMethod paymentMethod,
                             NotificationSender notificationSender,
                             DeliveryPartner deliveryPartner) {
                                paymentMethod.pay(order.getAmount());
                                notificationSender.send("Order placed successfully");
                                deliveryPartner.deliver(order.getProductName());
                                System.out.println();
                                String invoice = invoiceGenerator.generateInvoice(order);
                                System.out.println(invoice);


    }
}


// ================= MAIN =================
public class DesignAOnlineShoppingWorkflowSystem{

    public static void main(String[] args) {

        Order order = new Order("ORD101", "Laptop", 50000);

        PaymentMethod paymentMethod = new CreditCardPayment();

        NotificationSender notificationSender = new EmailNotification();

        DeliveryPartner deliveryPartner = new BikeDeliveryPartner();

        InvoiceGenerator invoiceGenerator = new InvoiceGenerator();

        OrderService service = new OrderService(invoiceGenerator);

        service.processOrder(order, paymentMethod, notificationSender, deliveryPartner);
    }
}