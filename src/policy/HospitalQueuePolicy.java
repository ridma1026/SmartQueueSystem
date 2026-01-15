package policy;

import model.Customer;
import java.util.Comparator;

public class HospitalQueuePolicy implements QueuePolicy {

    @Override
    public Comparator<Customer> getComparator() {
        return (c1, c2) -> Integer.compare(c1.getPriorityLevel(), c2.getPriorityLevel());
    }
}
