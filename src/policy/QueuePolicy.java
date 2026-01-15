package policy;

import model.Customer;
import java.util.Comparator;

public interface QueuePolicy {
    Comparator<Customer> getComparator();
}
