// TEST SCENARIOS
public class Main {

    private static final long MINUTE = 60000; // 1 MINUTE IN MS

    public static void main(String[] args) {
        testTask1();
        testTask2();
    }

// TASK 1: LINKED LIST TEST
    private static void testTask1() {
        System.out.println("===== TASK 1: ORDER LIST (LINKED LIST) =====");
        OrderList orders = new OrderList();
        long now = System.currentTimeMillis();

        // ADD 5 ORDERS
        orders.addOrder(new Order(101, "Max Black", 3, 2, now - 25 * MINUTE));
        orders.addOrder(new Order(102, "Caroline Channing", 5, 4, now - 20 * MINUTE));
        orders.addOrder(new Order(103, "Han Lee", 1, 1, now - 14 * MINUTE));
        orders.addOrder(new Order(104, "Earl Washington", 8, 6, now - 9 * MINUTE));
        orders.addOrder(new Order(105, "Sophie Kaczynsky", 2, 3, now - 3 * MINUTE));
        System.out.println("\n5 orders added:");
        orders.printList();

        // REMOVE ONE ORDER BY ID
        System.out.println("\nRemoving order #103...");
        System.out.println(orders.removeOrder(103) ? "Order removed." : "Order not found.");

        // SEARCH FOR AN ORDER BY ID
        System.out.println("\nSearching for order #104...");
        Order found = orders.findOrder(104);
        System.out.println(found != null ? "Found: " + found : "Order not found.");

        // PRINT FINAL LIST
        System.out.println("\nFinal list (" + orders.size() + " orders):");
        orders.printList();
    }

// TASK 2: QUEUE TEST
    private static void testTask2() {
        System.out.println("\n===== TASK 2: FOOD PREPARATION QUEUE =====");
        FoodQueue queue = new FoodQueue();
        long now = System.currentTimeMillis();

        // ADD 8 FOOD REQUESTS
        queue.enqueue(new FoodRequest(201, 2, now - 24 * MINUTE));
        queue.enqueue(new FoodRequest(202, 4, now - 21 * MINUTE));
        queue.enqueue(new FoodRequest(203, 1, now - 18 * MINUTE));
        queue.enqueue(new FoodRequest(204, 6, now - 15 * MINUTE));
        queue.enqueue(new FoodRequest(205, 3, now - 12 * MINUTE));
        queue.enqueue(new FoodRequest(206, 5, now - 9 * MINUTE));
        queue.enqueue(new FoodRequest(207, 2, now - 6 * MINUTE));
        queue.enqueue(new FoodRequest(208, 1, now - 3 * MINUTE));
        System.out.println("\n" + queue.size() + " requests added:");
        queue.printQueue();

        // PROCESS (DEQUEUE) 3 REQUESTS
        System.out.println("\nProcessing 3 requests...");
        for (int i = 0; i < 3; i++) {
            System.out.println("Processed: " + queue.dequeue());
        }

        // PRINT REMAINING QUEUE
        System.out.println("\nRemaining queue (" + queue.size() + " requests):");
        queue.printQueue();
    }
}