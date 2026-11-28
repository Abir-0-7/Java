import java.util.*;

// ================= NOTIFICATION SENDER =================
/*
Responsibilities:
- Represent generic notification sending behavior
*/

/*
TODO:
Complete interface declaration using proper keyword
*/
interface NotificationSender {

    /*
    TODO:
    Complete method declaration:

    - return type should allow no return value
    - method name should be send
    - first parameter datatype should store text data and name should be `recipient`
    - second parameter datatype should store text data and name should be `message`
    */
    void send(String recipient, String message);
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

    EMAIL sent to codechef@gmail.com: Order Placed
    */
    @Override
    public void send(String recipient, String message) {
        System.out.println("EMAIL sent to "+ recipient+ ": "+message);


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

    SMS sent to 9876543210: OTP Generated
    */
    @Override
    public void send(String recipient, String message) {
        System.out.println("SMS sent to "+ recipient+ ": "+message);

    }
}


// ================= PUSH NOTIFICATION =================
/*
Responsibilities:
- Send push notifications
*/

/*
TODO:
Complete class declaration:
- use proper keyword for interface implementation
- implement NotificationSender interface properly
*/
class PushNotification implements NotificationSender {

    /*
    TODO:
    Complete implementation details:
    - override send() method properly

    Print exact format:

    PUSH sent to DEVICE_101: Payment Successful
    */
    @Override
    public void send(String recipient, String message) {
        System.out.println("PUSH sent to "+ recipient+ ": "+message);

    }
}


// ================= NOTIFICATION HISTORY =================
/*
Responsibilities:
- Maintain notification delivery history
*/
class NotificationHistory {

    /*
    TODO:
    Create encapsulated collection:
    - records
    - collection should store text history records
    */
    private List<String> records;
    /*
    TODO:
    Initialize notification history storage
    */

    public NotificationHistory() {

        records = new ArrayList<>();
    }

    /*
    TODO:
    Store notification history record

    Parameters:
    - record should store notification history text
    */
    public void addRecord(String record) {
        records.add(record);
    }

    /*
    TODO:
    Print complete notification history

    Exact format:

    === Notification History ===
    EMAIL -> codechef@gmail.com
    SMS -> 9876543210
    PUSH -> DEVICE_101
    */
    public void printHistory() {
        System.out.println("=== Notification History ===");
        for (String record : records) {
            System.out.println(record);
        }

    }
}


// ================= NOTIFICATION SERVICE =================
/*
Responsibilities:
- Coordinate notification workflow
- Delegate notification sending
- Update notification history
*/
class NotificationService {

    /*
    TODO:
    Create encapsulated dependency:
    - NotificationHistory history
    */
   private NotificationHistory history;


    /*
    TODO:
    Initialize NotificationHistory dependency
    */
    public NotificationService(NotificationHistory history) {
        this.history=history;

    }

    /*
    TODO:
    Execute notification workflow

    Flow:
    1. send notification
    2. create history record
    3. store history record

    Important:
    - avoid channel-specific conditions
    - use abstraction and polymorphism

    Parameters:
    - sender should support NotificationSender abstraction
    - recipient should store receiver details
    - message should store notification content
    - channel should store notification type
    */
    public void processNotification(NotificationSender sender, String recipient, String message, String channel) {
        sender.send(recipient,message);
        String record=channel+" -> "+recipient;
        history.addRecord(record);

    }
}


// ================= MAIN =================
public class Design_A_Multi_Channel_Alert_System {

    public static void main(String[] args) {

        NotificationHistory history = new NotificationHistory();

        NotificationService service = new NotificationService(history);

        NotificationSender email = new EmailNotification();

        NotificationSender sms = new SMSNotification();

        NotificationSender push = new PushNotification();

        service.processNotification(email, "codechef@gmail.com", "Order Placed", "EMAIL");

        service.processNotification(sms, "9876543210", "OTP Generated", "SMS");

        service.processNotification(push, "DEVICE_101", "Payment Successful", "PUSH");

        System.out.println();

        history.printHistory();
    }
}