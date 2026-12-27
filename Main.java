// TEST SCENARIOS
public class Main {

    private static final long MINUTE = 60000; // 1 MINUTE IN MS

    public static void main(String[] args) {
        testTask1();
        testTask2();
        testTask3(); 
        testTask4();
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
    
// TASK 3: STACK TEST
    private static void testTask3() {
        System.out.println("\n===== TASK 3: COMPLETED ORDER STACK =====");
        CompletedOrderStack stack = new CompletedOrderStack();
        long now = System.currentTimeMillis();

        // ADD 5 COMPLETED ORDER RECORDS
        stack.push(new CompletedOrderRecord(301, "Oleg", now - 20 * MINUTE));
        stack.push(new CompletedOrderRecord(302, "Deke", now - 16 * MINUTE));
        stack.push(new CompletedOrderRecord(303, "Randy", now - 11 * MINUTE));
        stack.push(new CompletedOrderRecord(304, "Peach", now - 7 * MINUTE));
        stack.push(new CompletedOrderRecord(305, "Andy", now - 2 * MINUTE));
        System.out.println("\n" + stack.size() + " records added (top to bottom):");
        stack.printStack();

        // VIEW THE MOST RECENT RECORD
        System.out.println("\nTop record (peek): " + stack.peek());

        // PROCESS (POP) 2 RECORDS
        System.out.println("\nProcessing 2 records...");
        for (int i = 0; i < 2; i++) {
            System.out.println("Popped: " + stack.pop());
        }

        // PRINT REMAINING STACK
        System.out.println("\nRemaining stack (" + stack.size() + " records):");
        stack.printStack();
    }
    
// TASK 4: INTEGRATED SYSTEM TEST
    private static void testTask4() {
        System.out.println("\n===== TASK 4: RESTAURANT MANAGEMENT SYSTEM =====");
        RestaurantSystem restaurant = new RestaurantSystem();
        long now = System.currentTimeMillis();

        // ADD 10 ORDERS
        restaurant.addOrder(new Order(401, "Max Black", 3, 2, now - 40 * MINUTE));
        restaurant.addOrder(new Order(402, "Caroline Channing", 5, 4, now - 36 * MINUTE));
        restaurant.addOrder(new Order(403, "Han Lee", 1, 1, now - 33 * MINUTE));
        restaurant.addOrder(new Order(404, "Earl Washington", 8, 6, now - 30 * MINUTE));
        restaurant.addOrder(new Order(405, "Sophie Kaczynsky", 2, 3, now - 12 * MINUTE));
        restaurant.addOrder(new Order(406, "Oleg", 4, 5, now - 27 * MINUTE));
        restaurant.addOrder(new Order(407, "Deke", 6, 2, now - 8 * MINUTE));
        restaurant.addOrder(new Order(408, "Randy", 7, 1, now - 21 * MINUTE));
        restaurant.addOrder(new Order(409, "Peach", 9, 4, now - 5 * MINUTE));
        restaurant.addOrder(new Order(410, "Andy", 10, 3, now - 16 * MINUTE));

        // ADD 5 FOOD REQUESTS
        restaurant.addFoodRequest(new FoodRequest(401, 2, now - 38 * MINUTE));
        restaurant.addFoodRequest(new FoodRequest(402, 4, now - 34 * MINUTE));
        restaurant.addFoodRequest(new FoodRequest(403, 1, now - 31 * MINUTE));
        restaurant.addFoodRequest(new FoodRequest(404, 6, now - 28 * MINUTE));
        restaurant.addFoodRequest(new FoodRequest(405, 3, now - 10 * MINUTE));

        // ADD 2 COMPLETED ORDER RECORDS
        restaurant.addCompletedOrder(new CompletedOrderRecord(398, "Luis", now - 50 * MINUTE));
        restaurant.addCompletedOrder(new CompletedOrderRecord(399, "Robbie", now - 45 * MINUTE));
        System.out.println("\n10 orders, 5 food requests and 2 completed records added.");

        // PROCESS 4 FOOD REQUESTS
        System.out.println("\nProcessing 4 food requests...");
        for (int i = 0; i < 4; i++) {
            restaurant.processFoodRequest();
        }

        // PRINT FINAL SYSTEM STATE
        restaurant.printSystemState();

        // SORT REMAINING ORDERS BY WAITING TIME
        restaurant.printSortedOrders();
    }
}