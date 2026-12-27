import java.text.SimpleDateFormat;
import java.util.Date;

// COMPLETED ORDER INFO
public class CompletedOrderRecord {

    private int orderId; // COMPLETED ORDER ID
    private String customerName;
    private long completionTime; // COMPLETION TIME (MS)

// CREATE COMPLETED ORDER RECORD
    public CompletedOrderRecord(int orderId, String customerName, long completionTime) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.completionTime = completionTime;
    }

// GETTERS
    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public long getCompletionTime() {
        return completionTime;
    }

// RETURNS RECORD INFO AS STRING
    @Override
    public String toString() {
        String time = new SimpleDateFormat("HH:mm").format(new Date(completionTime));
        return "Completed Order #" + orderId + " | Customer: " + customerName
                + " | Completed at: " + time;
    }
}