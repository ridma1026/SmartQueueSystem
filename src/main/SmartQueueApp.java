package main;

import model.Customer;
import policy.FifoQueuePolicy;
import policy.QueuePolicy;
import service.QueueManager;
import service.ServiceCounter;

public class SmartQueueApp {

    public static void main(String[] args) {

        // Choose queue policy
        QueuePolicy policy = new FifoQueuePolicy();

        // Create queue manager
        QueueManager queueManager = new QueueManager(policy);

        // Start service counters
        ServiceCounter counter1 = new ServiceCounter("Counter 1", queueManager);
        ServiceCounter counter2 = new ServiceCounter("Counter 2", queueManager);

        counter1.start();
        counter2.start();

        // ✅ Add customers (id, name, priorityLevel, estimatedServiceTime)
        queueManager.addCustomer(new Customer(1, "Alice", 3, 3));
        queueManager.addCustomer(new Customer(2, "Bob", 5, 5));
        queueManager.addCustomer(new Customer(3, "Charlie", 2, 2));
        queueManager.addCustomer(new Customer(4, "Diana", 4, 4));

        // Allow system to process customers
        try {
            Thread.sleep(15000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Final report
        System.out.println("\n===== FINAL QUEUE REPORT =====");
        System.out.println("Total customers served: "
                + queueManager.getTotalCustomersServed());
        System.out.println("Average service time: "
                + queueManager.getAverageServiceTime() + " seconds");

        System.out.println("===== SYSTEM SHUTDOWN =====");
        System.exit(0);
    }
}
