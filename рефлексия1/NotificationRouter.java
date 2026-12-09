public class NotificationRouter {

    public static String getRoutingKey(Notification notification) {
        return switch (notification) {
            case EmailNotification email -> "email:" + email.email();
            case Notifications.SmsNotification sms -> "sms:" + sms.getPhone();
            case PushNotification push -> "push:" + push.getDeviceId();
        };
    }
}
