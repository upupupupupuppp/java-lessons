import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        System.out.println("TASK 1");

        PaymentTransaction payment = new PaymentTransaction(
                "TX-001",
                new BigDecimal("100.50"),
                PaymentStatus.SUCCESS,
                LocalDateTime.now()
        );

        System.out.println(payment);

        System.out.println("\nTASK 2");

        Notification email = new EmailNotification(
                "user@mail.com",
                "Hello!"
        );

        Notification sms = new Notifications.SmsNotification(
                "+79991234567",
                "Your code is 1234"
        );

        Notification push = new PushNotification(
                "device-123",
                "New notification"
        );

        System.out.println(NotificationRouter.getRoutingKey(email));
        System.out.println(NotificationRouter.getRoutingKey(sms));
        System.out.println(NotificationRouter.getRoutingKey(push));

        System.out.println("\nTASK 3");

        DataProcessor processor = new DataProcessor();
        processor.process();

        System.out.println("\nANONYMOUS CLASS EXAMPLE");

        Animal animal = new Animal() {
            @Override
            public void makeSound() {
                System.out.println("Woof!");
            }

            @Override
            public void move() {
                System.out.println("Running...");
            }
        };

        animal.makeSound();
        animal.move();
    }
}
