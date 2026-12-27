// RESTAURANT SYSTEM (LINKED LIST + QUEUE + STACK + SORTING)
public class RestaurantSystem {

    private OrderList orderList = new OrderList(); // ACTIVE ORDERS
    private FoodQueue foodQueue = new FoodQueue(); // FOOD REQUESTS
    private CompletedOrderStack completedStack = new CompletedOrderStack(); // COMPLETED ORDERS

// ADD NEW ORDER TO THE SYSTEM
    public void addOrder(Order order) {
        if (orderList.findOrder(order.getOrderId()) != null) { // ORDER ID MUST BE UNIQUE
            System.out.println("Order #" + order.getOrderId() + " already exists.");
            return;
        }
        orderList.addOrder(order);
    }

// ADD FOOD REQUEST FOR AN ACTIVE ORDER
    public void addFoodRequest(FoodRequest request) {
        if (orderList.findOrder(request.getOrderId()) == null) { // ORDER MUST BE ACTIVE
            System.out.println("Order #" + request.getOrderId() + " not found.");
            return;
        }
        foodQueue.enqueue(request);
    }

// ADD COMPLETED ORDER RECORD
    public void addCompletedOrder(CompletedOrderRecord record) {
        completedStack.push(record);
    }

// PROCESS NEXT FOOD REQUEST
    public void processFoodRequest() {
        FoodRequest request = foodQueue.dequeue(); // TAKE THE FIRST REQUEST
        if (request == null) {
            System.out.println("No food request to process.");
            return;
        }

        Order order = orderList.findOrder(request.getOrderId());
        if (order == null) { // ORDER IS NOT ACTIVE ANYMORE
            System.out.println("Order #" + request.getOrderId() + " is not active, request skipped.");
            return;
        }

        orderList.removeOrder(order.getOrderId()); // REMOVE FROM ACTIVE ORDERS
        addCompletedOrder(new CompletedOrderRecord(order.getOrderId(),
                order.getCustomerName(), System.currentTimeMillis())); // SAVE AS COMPLETED
        System.out.println("Processed: Order #" + order.getOrderId()
                + " (" + order.getCustomerName() + ")");
    }

// INSERTION SORT BY WAITING TIME (LONGEST WAITING FIRST)
    private void insertionSort(Order[] orders) {
        for (int i = 1; i < orders.length; i++) {
            Order key = orders[i]; // ORDER TO INSERT
            int j = i - 1;

            // SMALLER ORDER TIME MEANS LONGER WAITING
            while (j >= 0 && orders[j].getOrderTime() > key.getOrderTime()) {
                orders[j + 1] = orders[j]; // SHIFT TO THE RIGHT
                j--;
            }
            orders[j + 1] = key; // PUT INTO CORRECT PLACE
        }
    }

// PRINT ACTIVE ORDERS (LINKED LIST)
    public void printOrders() {
        System.out.println("\nActive orders (" + orderList.size() + "):");
        orderList.printList();
    }

// PRINT FOOD REQUESTS (QUEUE)
    public void printFoodRequests() {
        System.out.println("\nWaiting food requests (" + foodQueue.size() + "):");
        foodQueue.printQueue();
    }

// PRINT COMPLETED ORDERS (STACK)
    public void printCompletedOrders() {
        System.out.println("\nCompleted orders (" + completedStack.size() + "):");
        completedStack.printStack();
    }

// PRINT ORDERS SORTED BY WAITING TIME
    public void printSortedOrders() {
        Order[] orders = orderList.toArray();
        insertionSort(orders);

        System.out.println("\nOrders sorted by waiting time (longest first):");
        for (Order order : orders) {
            System.out.println(order);
        }
    }

// PRINT COMPLETE SYSTEM STATE
    public void printSystemState() {
        System.out.println("\n----- SYSTEM STATE -----");
        printOrders();
        printFoodRequests();
        printCompletedOrders();
    }
}