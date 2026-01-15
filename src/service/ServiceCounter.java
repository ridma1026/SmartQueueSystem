package service;

import model.Customer;

public class ServiceCounter extends Thread {

    private final QueueManager queueManager;
    private final String counterName;

    public ServiceCounter(String counterName, QueueManager queueManager) {
        this.counterName = counterName;
        this.queueManager = queueManager;
    }

    @Override
    public void run() {
        while (true) {
            Customer customer = queueManager.getNextCustomer();

            System.out.println(counterName + " serving: " + customer.getName());

            try {
                // Simulate service time
                Thread.sleep(customer.getEstimatedServiceTime() * 1000L);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }

            // 🔹 RECORD SERVICE STATS
            queueManager.recordService(customer);

            System.out.println(counterName + " finished serving: " + customer.getName());
        }
    }
}
