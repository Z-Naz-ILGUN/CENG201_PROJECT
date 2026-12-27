// QUEUE WITH LINKED LIST (FIFO)
public class FoodQueue {

// NODE OF THE QUEUE
    private static class Node {
        FoodRequest data;
        Node next;

        Node(FoodRequest data) {
            this.data = data;
        }
    }

    private Node front; // NEXT REQUEST TO PROCESS
    private Node rear; // LAST ADDED REQUEST
    private int size;

// ADD FOOD REQUEST TO QUEUE
    public void enqueue(FoodRequest request) {
        Node newNode = new Node(request);

        if (front == null) { // IF THE QUEUE IS EMPTY
            front = newNode;
        } else {
            rear.next = newNode; // LINK NEW NODE
        }
        rear = newNode; // UPDATE REAR
        size++;
    }

// REMOVE AND RETURN THE FIRST REQUEST
    public FoodRequest dequeue() {
        if (front == null) {
            return null; // QUEUE IS EMPTY
        }
        FoodRequest request = front.data;
        front = front.next; // REMOVE FRONT NODE

        if (front == null) { // IF THE LAST REQUEST IS REMOVED
            rear = null;
        }
        size--;
        return request;
    }

// RETURNS QUEUE SIZE
    public int size() {
        return size;
    }

// PRINTS QUEUE
    public void printQueue() {
        if (front == null) {
            System.out.println("No waiting requests.");
            return;
        }
        Node current = front;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}