package model;

import exception.InvalidCustomerException;

public class Customer {

    private int id;
    private String name;
    private int priorityLevel;
    private int estimatedServiceTime;

    public Customer(int id, String name, int priorityLevel, int estimatedServiceTime) {

        if (id <= 0) {
            throw new InvalidCustomerException("Customer ID must be positive");
        }

        if (name == null || name.isEmpty()) {
            throw new InvalidCustomerException("Customer name cannot be empty");
        }

        if (priorityLevel < 1 || priorityLevel > 3) {
            throw new InvalidCustomerException("Priority level must be between 1 and 3");
        }

        if (estimatedServiceTime <= 0) {
            throw new InvalidCustomerException("Service time must be greater than zero");
        }

        this.id = id;
        this.name = name;
        this.priorityLevel = priorityLevel;
        this.estimatedServiceTime = estimatedServiceTime;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPriorityLevel() {
        return priorityLevel;
    }

    public int getEstimatedServiceTime() {
        return estimatedServiceTime;
    }
}
