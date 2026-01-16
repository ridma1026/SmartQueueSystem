package service;

import model.Customer;

public class ServiceCounter extends Thread {

    private final QueueManager queueManager;
    private final String counterName;
    private volatile boolean running = true;

    public ServiceCounter(String counterName, QueueManager queueManager) {
        this.counterName = counterName;
        this.queueManager = queueManager;
    }

    public void stopCounter() {
        running = false;
        interrupt();
    }

    @Override
    public void run() {
        while (running) {
            Customer customer = queueManager.getNextCustomer();
            if (customer == null) break;

            try {
                Thread.sleep(customer.getEstimatedServiceTime() * 1000L);
            } catch (InterruptedException e) {
                break;
            }

            queueManager.recordService(customer);
        }
    }

    public String getCounterName() {
        return counterName;
    }
}
