// STACK WITH LINKED LIST (LIFO)
public class CompletedOrderStack {

// NODE OF THE STACK
    private static class Node {
        CompletedOrderRecord data;
        Node next;

        Node(CompletedOrderRecord data) {
            this.data = data;
        }
    }

    private Node top; // MOST RECENT RECORD
    private int size;

// PUSH RECORD TO STACK
    public void push(CompletedOrderRecord record) {
        Node newNode = new Node(record);
        newNode.next = top; // LINK NEW NODE
        top = newNode; // UPDATE TOP
        size++;
    }

// POP RECORD FROM STACK
    public CompletedOrderRecord pop() {
        if (top == null) {
            return null; // STACK IS EMPTY
        }
        CompletedOrderRecord record = top.data;
        top = top.next; // REMOVE TOP NODE
        size--;
        return record;
    }

// VIEW TOP RECORD WITHOUT REMOVING
    public CompletedOrderRecord peek() {
        if (top == null) {
            return null; // STACK IS EMPTY
        }
        return top.data;
    }

// RETURNS STACK SIZE
    public int size() {
        return size;
    }

// PRINTS STACK FROM TOP TO BOTTOM
    public void printStack() {
        if (top == null) {
            System.out.println("No completed orders.");
            return;
        }
        Node current = top;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}