
import java.math.BigDecimal;
import java.time.LocalDateTime;

// 1

// Перечисление статусов платежа
enum PaymentStatus {
    SUCCESS,
    PENDING,
    FAILED
}

// Record для хранения информации о платеже
record PaymentTransaction(
        String id,
        BigDecimal amount,
        PaymentStatus status,
        LocalDateTime createdAt
) {

    // Переопределяем toString()
    @Override
    public String toString() {
        return "PaymentTransaction {" +
                "id='" + id + '\'' +
                ", amount=" + amount.toPlainString() + " RUB" +
                ", status=" + status.name().toLowerCase() +
                ", createdAt=" + createdAt +
                '}';
    }
}


// 2

// Sealed-интерфейс с тремя разрешёнными реализациями
sealed interface Notification
        permits EmailNotification,
        Notifications.SmsNotification,
        PushNotification {
}

// EmailNotification — реализация через record
record EmailNotification(String email, String message)
        implements Notification {
}

// Внешний класс для размещения вложенного SMS-класса
class Notifications {

    // Static nested class
    static final class SmsNotification implements Notification {

        private final String phone;
        private final String message;

        public SmsNotification(String phone, String message) {
            this.phone = phone;
            this.message = message;
        }

        public String getPhone() {
            return phone;
        }

        public String getMessage() {
            return message;
        }
    }
}

// PushNotification — обычный класс
final class PushNotification implements Notification {

    private final String deviceId;
    private final String message;

    public PushNotification(String deviceId, String message) {
        this.deviceId = deviceId;
        this.message = message;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public String getMessage() {
        return message;
    }
}

// Класс для определения маршрута уведомления
class NotificationRouter {

    public static String getRoutingKey(Notification notification) {

        return switch (notification) {

            case EmailNotification email ->
                    "email:" + email.email();

            case Notifications.SmsNotification sms ->
                    "sms:" + sms.getPhone();

            case PushNotification push ->
                    "push:" + push.getDeviceId();
        };
    }
}


// 3

class DataProcessor {

    // Используем лямбду вместо анонимного класса
    public void process() {

        Thread thread = new Thread(() ->
                System.out.println("processing in background...")
        );

        thread.start();
    }
}

// Абстрактный класс для примера анонимного класса
abstract class Animal {

    abstract void makeSound();

    abstract void move();
}

// мейн

public class Main {

    public static void main(String[] args) {

        // проверка 1
        System.out.println("1");

        PaymentTransaction payment = new PaymentTransaction(
                "TX-001",
                new BigDecimal("100.50"),
                PaymentStatus.SUCCESS,
                LocalDateTime.now()
        );

        System.out.println(payment);


        // проверка 2
        System.out.println("\n2");

        // Создаём Email
        Notification email = new EmailNotification(
                "user@mail.com",
                "Hello!"
        );

        // Создаём SMS
        Notification sms = new Notifications.SmsNotification(
                "+79991234567",
                "Your code is 1234"
        );

        // Создаём Push
        Notification push = new PushNotification(
                "device-123",
                "New notification"
        );

        // Получаем маршруты уведомлений
        System.out.println(
                NotificationRouter.getRoutingKey(email)
        );

        System.out.println(
                NotificationRouter.getRoutingKey(sms)
        );

        System.out.println(
                NotificationRouter.getRoutingKey(push)
        );


        // проверка 3

        System.out.println("\n3");

        DataProcessor processor = new DataProcessor();
        processor.process();


        // Пример анонимного класса
        System.out.println("\nанонимный класс");

        Animal animal = new Animal() {

            @Override
            void makeSound() {
                System.out.println("Woof!");
            }

            @Override
            void move() {
                System.out.println("Running...");
            }
        };

        animal.makeSound();
        animal.move();
    }
}

