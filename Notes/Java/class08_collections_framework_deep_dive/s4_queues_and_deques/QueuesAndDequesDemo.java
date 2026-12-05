package class08_collections_framework_deep_dive.s4_queues_and_deques;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Deque;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * QueuesAndDequesDemo — Demonstrates FIFO queues, LIFO stacks with ArrayDeque,
 * and Min-Heap / Max-Heap PriorityQueues.
 */
public class QueuesAndDequesDemo {

    record SupportTicket(String id, int severity, String description) {}

    public static void main(String[] args) {
        System.out.println("=== 1. Standard FIFO Queue with ArrayDeque ===");
        Queue<String> customerQueue = new ArrayDeque<>();
        customerQueue.offer("Customer 1: Alice");
        customerQueue.offer("Customer 2: Bob");
        customerQueue.offer("Customer 3: Charlie");

        System.out.println("Queue head (peek): " + customerQueue.peek());
        while (!customerQueue.isEmpty()) {
            System.out.println("Serving: " + customerQueue.poll());
        }

        System.out.println("\n=== 2. Modern LIFO Stack with ArrayDeque (Replacing legacy Stack) ===");
        Deque<String> undoStack = new ArrayDeque<>();
        undoStack.push("Action 1: Type 'Hello'");
        undoStack.push("Action 2: Format Bold");
        undoStack.push("Action 3: Add Image");

        System.out.println("Top of stack (peek): " + undoStack.peek());
        while (!undoStack.isEmpty()) {
            System.out.println("Undoing: " + undoStack.pop());
        }

        System.out.println("\n=== 3. PriorityQueue (Binary Min-Heap) ===");
        // Natural ordering for integers produces a Min-Heap (smallest number first)
        Queue<Integer> minHeap = new PriorityQueue<>();
        minHeap.offer(45);
        minHeap.offer(12);
        minHeap.offer(89);
        minHeap.offer(7);

        System.out.println("Polling from Min-Heap (automatically sorted by priority):");
        while (!minHeap.isEmpty()) {
            System.out.print(minHeap.poll() + " ");
        }
        System.out.println();

        System.out.println("\n=== 4. Custom PriorityQueue for Emergency Support Tickets ===");
        // Severity: 1 = Critical (Highest Priority), 5 = Minor (Lowest Priority)
        Comparator<SupportTicket> ticketPriority = Comparator.comparingInt(SupportTicket::severity);
        Queue<SupportTicket> triageQueue = new PriorityQueue<>(ticketPriority);

        triageQueue.offer(new SupportTicket("TCK-101", 3, "Button misaligned on profile"));
        triageQueue.offer(new SupportTicket("TCK-102", 1, "DATABASE DOWN! Production outage!"));
        triageQueue.offer(new SupportTicket("TCK-103", 2, "Payment webhook timeout"));
        triageQueue.offer(new SupportTicket("TCK-104", 1, "SECURITY BREACH! Unauthorized root login!"));

        System.out.println("Triage handling order:");
        while (!triageQueue.isEmpty()) {
            SupportTicket ticket = triageQueue.poll();
            System.out.printf("  [Severity %d] %s -> %s%n", ticket.severity(), ticket.id(), ticket.description());
        }
    }
}
