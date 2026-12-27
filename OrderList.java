// SINGLY LINKED LIST
public class OrderList {

// NODE OF THE LINKED LIST
    private static class Node {
        Order data;
        Node next; // REFERENCE TO THE NEXT NODE

        Node(Order data) {
            this.data = data;
        }
    }

    private Node head; // FIRST NODE
    private Node tail; // LAST NODE
    private int size;

// ADDS ORDER TO THE END OF THE LIST
    public void addOrder(Order o) {
        Node newNode = new Node(o);

        if (head == null) { // IF THE LIST IS EMPTY NEW NODE BECOMES HEAD
            head = newNode;
        } else {
            tail.next = newNode; // ATTACH NEW NODE AT THE END
        }
        tail = newNode; // UPDATE TAIL
        size++;
    }

// REMOVE ORDER WITH ID NUMBER
    public boolean removeOrder(int id) {
        Node previous = null;
        Node current = head;

        while (current != null && current.data.getOrderId() != id) { // SEARCH FOR THE ORDER
            previous = current;
            current = current.next;
        }

        if (current == null) {
            return false; // ORDER NOT FOUND
        }

        if (previous == null) { // IF THE FIRST NODE IS REMOVED
            head = current.next;
        } else {
            previous.next = current.next; // SKIP THE REMOVED NODE
        }

        if (current == tail) { // IF THE LAST NODE IS REMOVED
            tail = previous;
        }
        size--;
        return true;
    }

// FIND ORDER WITH ID NUMBER
    public Order findOrder(int id) {
        Node current = head;
        while (current != null) {
            if (current.data.getOrderId() == id) {
                return current.data; // ORDER FOUND
            }
            current = current.next;
        }
        return null; // ORDER NOT FOUND
    }

// RETURNS LIST SIZE
    public int size() {
        return size;
    }

    // COPIES ORDERS TO AN ARRAY FOR SORTING
    public Order[] toArray() {
        Order[] array = new Order[size];
        Node current = head;
        for (int i = 0; i < size; i++) {
            array[i] = current.data;
            current = current.next;
        }
        return array;
    }

// PRINTS ALL ORDERS
    public void printList() {
        if (head == null) {
            System.out.println("No active orders.");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}