package Week4;

import java.util.LinkedList;
import java.util.NoSuchElementException;

public class LinkedListImplementation {

    // Internal LinkedList backing our FIFO queue abstraction
    private final LinkedList<String> queueList;

    // Constructor
    public LinkedListImplementation() {
        this.queueList = new LinkedList<>();
    }

    // 1. ENQUEUE: Adds an element to the rear (tail) of the queue
    public void enqueue(String task) {
        if (task != null && !task.trim().isEmpty()) {
            String cleanTask = task.trim();
            queueList.addLast(cleanTask); // Appends to the tail
            System.out.println("Enqueued: \"" + cleanTask + "\"");
        } else {
            System.out.println("Error: Cannot enqueue an empty or null task.");
        }
    }

    // 2. DEQUEUE: Removes and returns the element from the front (head) of the queue
    public String dequeue() {
        try {
            // removeFirst() automatically drops and returns the front node element
            String removedElement = queueList.removeFirst();
            System.out.println("Dequeued: \"" + removedElement + "\"");
            return removedElement;
        } catch (NoSuchElementException e) {
            System.out.println("Error: Underflow detected. Cannot dequeue from an empty queue.");
            return null;
        }
    }

    // 3. PEEK: Looks at the front element without removing it
    public void peekFront() {
        if (!queueList.isEmpty()) {
            System.out.println("Front Element: \"" + queueList.getFirst() + "\"");
        } else {
            System.out.println("Notice: The queue is currently empty.");
        }
    }

    // Utility helper to visualize current queue structure
    public void displayQueue() {
        System.out.println("\n--- Queue State (FRONT -> REAR) ---");
        if (queueList.isEmpty()) {
            System.out.println("[ Empty Queue Buffer ]");
        } else {
            System.out.print("FRONT [ ");
            for (int i = 0; i < queueList.size(); i++) {
                System.out.print(queueList.get(i));
                if (i < queueList.size() - 1) {
                    System.out.print(" -> ");
                }
            }
            System.out.println(" ] REAR (Size: " + queueList.size() + ")");
        }
        System.out.println("-----------------------------------\n");
    }

    // ==========================================
    // EXECUTION RUN
    // ==========================================
    public static void main(String[] args) {
        LinkedListImplementation printQueue = new LinkedListImplementation();

        // 1. Testing Enqueue Operations
        System.out.println("=== Executing Enqueue Operations ===");
        printQueue.enqueue("Initialize Server Setup");
        printQueue.enqueue("Process DB Migrations");
        printQueue.enqueue("Compile Source Binaries");
        printQueue.displayQueue();

        // Check the front task ahead of execution
        printQueue.peekFront();
        System.out.println();

        // 2. Testing Dequeue Operations (FIFO order)
        System.out.println("=== Executing Dequeue Operations ===");
        printQueue.dequeue(); // Should drop "Initialize Server Setup"
        printQueue.dequeue(); // Should drop "Process DB Migrations"
        printQueue.displayQueue();

        // 3. Testing Boundary Conditions
        System.out.println("=== Executing Underflow Boundary Test ===");
        printQueue.dequeue(); // Clears the final element
        printQueue.dequeue(); // Triggers empty safety block alert
    }
}