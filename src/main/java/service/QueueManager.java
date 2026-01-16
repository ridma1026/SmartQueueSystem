package service;

import model.Customer;
import policy.QueuePolicy;

import java.util.*;

public class QueueManager {

    private PriorityQueue<Customer> queue;
    private QueuePolicy policy;

    // Statistics
    private int totalCustomersServed = 0;
    private int totalServiceTime = 0;

    public QueueManager(QueuePolicy policy) {
        this.policy = policy;
        this.queue = new PriorityQueue<>(policy.getComparator());
    }

    // 🔹 Change queue policy dynamically (GUI)
    public synchronized void changePolicy(QueuePolicy newPolicy) {
        this.policy = newPolicy;

        PriorityQueue<Customer> newQueue =
                new PriorityQueue<>(newPolicy.getComparator());
        newQueue.addAll(queue);

        queue = newQueue;
    }

    // 🔹 Add customer
    public synchronized void addCustomer(Customer customer) {
        queue.add(customer);
        notifyAll();
    }

    // 🔹 Get next customer (for counters)
    public synchronized Customer getNextCustomer() {
        while (queue.isEmpty()) {
            try {
                wait();
            } catch (InterruptedException e) {
                return null;
            }
        }
        return queue.poll();
    }

    // 🔹 Snapshot of queue for GUI
    public synchronized List<Customer> getQueueSnapshot() {
        return new ArrayList<>(queue);
    }

    // 🔹 Record service
    public synchronized void recordService(Customer customer) {
        totalCustomersServed++;
        totalServiceTime += customer.getEstimatedServiceTime();
    }

    public synchronized int getTotalCustomersServed() {
        return totalCustomersServed;
    }

    public synchronized double getAverageServiceTime() {
        if (totalCustomersServed == 0) return 0;
        return (double) totalServiceTime / totalCustomersServed;
    }
}
