import java.text.SimpleDateFormat;
import java.util.Date;

// ORDER INFO
public class Order {

    private int orderId; // UNIQUE ORDER ID
    private String customerName;
    private int tableNumber;
    private int itemCount; // NUMBER OF FOOD ITEMS
    private long orderTime; // CREATION TIME (MS)

// CREATES AN ORDER OBJECT
    public Order(int orderId, String customerName, int tableNumber, int itemCount, long orderTime) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.tableNumber = tableNumber;
        this.itemCount = itemCount;
        this.orderTime = orderTime;
    }

// GETTERS
    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getTableNumber() {
        return tableNumber;
    }

    public int getItemCount() {
        return itemCount;
    }

    public long getOrderTime() {
        return orderTime;
    }

// RETURNS WAITING TIME IN MINUTES
    public long getWaitingMinutes() {
        return (System.currentTimeMillis() - orderTime) / 60000; // MS TO MINUTES
    }

// RETURNS ORDER INFO AS STRING
    @Override
    public String toString() {
        String time = new SimpleDateFormat("HH:mm").format(new Date(orderTime));
        return "Order #" + orderId + " | Customer: " + customerName + " | Table: " + tableNumber
                + " | Items: " + itemCount + " | Time: " + time
                + " | Waiting: " + getWaitingMinutes() + " min";
    }
}