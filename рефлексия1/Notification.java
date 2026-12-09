public sealed interface Notification
        permits EmailNotification, Notifications.SmsNotification, PushNotification {
}
