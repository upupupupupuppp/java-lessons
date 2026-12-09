import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PaymentTransaction(
        String id,
        BigDecimal amount,
        PaymentStatus status,
        LocalDateTime createdAt
) {
    @Override
    public String toString() {
        return "PaymentTransaction{" +
                "id='" + id + '\'' +
                ", amount=" + amount.toPlainString() + " RUB" +
                ", status=" + status.name().toLowerCase() +
                ", createdAt=" + createdAt +
                '}';
    }
}
