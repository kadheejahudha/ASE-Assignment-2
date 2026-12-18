
import java.math.BigDecimal;
import java.time.LocalDate;

public class Payment {

    private String paymentID;
    private BigDecimal amount;
    private LocalDate paymentDate;
    private String paymentStatus;

    public Payment(String paymentID, BigDecimal amount,
                   LocalDate paymentDate, String paymentStatus) {

        if (paymentID == null || paymentID.trim().isEmpty()) {
            throw new IllegalArgumentException("Payment ID is required.");
        }

        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Payment amount cannot be negative or null.");
        }

        if (paymentDate == null) {
            throw new IllegalArgumentException("Payment date is required.");
        }

        if (paymentStatus == null || paymentStatus.trim().isEmpty()) {
            throw new IllegalArgumentException("Payment status is required.");
        }

        this.paymentID = paymentID;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.paymentStatus = paymentStatus;
    }

    public void processPayment() {
        this.paymentStatus = "PAID";
        this.paymentDate = LocalDate.now();
    }

    public BigDecimal calculateTotal() {
        return amount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setAmount(BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Payment amount cannot be negative or null.");
        }

        this.amount = amount;
    }
}
