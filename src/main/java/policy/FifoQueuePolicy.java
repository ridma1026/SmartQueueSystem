package policy;

import model.Customer;
import java.util.Comparator;

public class FifoQueuePolicy implements QueuePolicy {

    @Override
    public Comparator<Customer> getComparator() {
        return Comparator.comparingInt(Customer::getId);
    }
}
