// Step 1: Create an interface for the notification (Product)
interface Notification {
    void send(String message);
    String getType();
}

// Step 2: Create concrete classes implementing the Notification interface
class EmailNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("Sending Email: " + message);
        // Actual email sending logic would go here
    }

    @Override
    public String getType() {
        return "Email";
    }
}

class SMSNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("Sending SMS: " + message);
        // Actual SMS sending logic would go here
    }

    @Override
    public String getType() {
        return "SMS";
    }
}

class PushNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("Sending Push Notification: " + message);
        // Actual push notification logic would go here
    }

    @Override
    public String getType() {
        return "Push";
    }
}

// Step 3: Create a factory class to generate objects of concrete classes
class NotificationFactory {
    // Factory method to create notification objects
    public Notification createNotification(String type) {
        if (type == null) {
            return null;
        }

        switch (type.toLowerCase()) {
            case "email":
                return new EmailNotification();
            case "sms":
                return new SMSNotification();
            case "push":
                return new PushNotification();
            default:
                throw new IllegalArgumentException("Unknown notification type: " + type);
        }
    }
}

// Step 4: Demonstrate the Factory pattern
public class NotificationDemo {
    public static void main(String[] args) {
        // Create the factory
        NotificationFactory factory = new NotificationFactory();

        // Create different types of notifications
        Notification emailNotification = factory.createNotification("Email");
        Notification smsNotification = factory.createNotification("SMS");
        Notification pushNotification = factory.createNotification("Push");

        // Send notifications
        emailNotification.send("Your order has been shipped!");
        smsNotification.send("Your OTP is 123456");
        pushNotification.send("New message received");

        // Get notification types
        System.out.println("\nNotification Types:");
        System.out.println("Type 1: " + emailNotification.getType());
        System.out.println("Type 2: " + smsNotification.getType());
        System.out.println("Type 3: " + pushNotification.getType());

        // Test with invalid type
        try {
            Notification invalidNotification = factory.createNotification("Fax");
        } catch (IllegalArgumentException e) {
            System.out.println("\nError: " + e.getMessage());
        }
    }
}