public class Notifications {

    public static final class SmsNotification implements Notification {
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
