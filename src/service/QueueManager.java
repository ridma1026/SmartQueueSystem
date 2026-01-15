package service;

import model.Customer;
import policy.QueuePolicy;

import java.util.PriorityQueue;
import java.util.Queue;

public class QueueManager {

    private final Queue<Customer> queue;

    // 🔹 Statistics variables
    private int totalCustomersServed = 0;
    private int totalServiceTime = 0;

    public QueueManager(QueuePolicy policy) {
        this.queue = new PriorityQueue<>(policy.getComparator());
    }

    // Add customer to queue
    public synchronized void addCustomer(Customer customer) {
        queue.add(customer);
        System.out.println("Added to queue: " + customer.getName());
        notifyAll();
    }

    // Remove customer from queue
    public synchronized Customer getNextCustomer() {
        while (queue.isEmpty()) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        return queue.poll();
    }

    // 🔹 RECORD SERVICE DETAILS
    public synchronized void recordService(Customer customer) {
        totalCustomersServed++;
        totalServiceTime += customer.getEstimatedServiceTime();
    }

    // 🔹 GET TOTAL CUSTOMERS SERVED
    public int getTotalCustomersServed() {
        return totalCustomersServed;
    }

    // 🔹 GET AVERAGE SERVICE TIME
    public double getAverageServiceTime() {
        if (totalCustomersServed == 0) return 0;
        return (double) totalServiceTime / totalCustomersServed;
    }
}
