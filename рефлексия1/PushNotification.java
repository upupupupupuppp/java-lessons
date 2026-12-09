public final class PushNotification implements Notification {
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
