import java.text.SimpleDateFormat;
import java.util.Date;

// FOOD REQUEST INFO
public class FoodRequest {

    private int orderId; // ORDER THAT THE REQUEST BELONGS TO
    private int foodRequestCount; // NUMBER OF REQUESTED FOODS
    private long requestTime; // REQUEST TIME (MS)

// CREATE FOOD REQUEST
    public FoodRequest(int orderId, int foodRequestCount, long requestTime) {
        this.orderId = orderId;
        this.foodRequestCount = foodRequestCount;
        this.requestTime = requestTime;
    }

// GETTERS
    public int getOrderId() {
        return orderId;
    }

    public int getFoodRequestCount() {
        return foodRequestCount;
    }

    public long getRequestTime() {
        return requestTime;
    }

// RETURNS REQUEST INFO AS STRING
    @Override
    public String toString() {
        String time = new SimpleDateFormat("HH:mm").format(new Date(requestTime));
        return "Request for Order #" + orderId + " | Food count: " + foodRequestCount
                + " | Time: " + time;
    }
}