abstract class Notification {
    protected String recipient;
    protected String message;  //method creating

    // Constructor
    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    // Abstract method
    public abstract void send() throws Exception;
}

// Subclass SMSNotification
class SMSNotification extends Notification {

    // Constructor for subclasss Smsnotification
    public SMSNotification(String recipient, String message) {
        super(recipient, message);
    }

    public void send() throws Exception {
        if (recipient == null || recipient.isEmpty()) {
            throw new Exception("Recipient number is missing! please fill in your name");
        }
        System.out.println("Sending SMS to " + recipient + ": " + message);
    }
}

// Subclass PushNotification
class PushNotification extends Notification {

    // Constructor
    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public void send() throws Exception {
        if (recipient == null || recipient.isEmpty()) {
            throw new Exception("Recipient ID is missing!");
        }
        System.out.println("Sending Push Notification to " + recipient + ": " + message);
    }
}

// Main class to test the Notification System
public class Notifications {
    public static void main(String[] args) {
        try {
            SMSNotification sms = new SMSNotification("", "Your code is 1234.");
            sms.send();

            PushNotification push = new PushNotification("hanni", "Welcome to our service!");
            push.send();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}








