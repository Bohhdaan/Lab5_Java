import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.logging.Logger;

public class GenericRepository<T> {

    private final List<T> items = new ArrayList<>();
    private final IdentityExtractor<T> identityExtractor;
    private final Logger logger = LoggerService.getLogger();

    public GenericRepository(IdentityExtractor<T> identityExtractor) {
        this.identityExtractor = identityExtractor;
    }

    public void add(T item) {
        items.add(item);
        logger.info("Added: " + item);
    }

    public boolean remove(T item) {
        boolean result = items.remove(item);
        logger.info("Removed: " + item + " -> " + result);
        return result;
    }

    public List<T> getAll() {
        return new ArrayList<>(items);
    }

    public int size() {
        return items.size();
    }

    public T findByIdentity(Object identity) {
        for (T item : items) {
            Object id = identityExtractor.extract(item);
            if (id == null && identity == null) {
                logger.info("Found by identity null: " + item);
                return item;
            }
            if (id != null && id.equals(identity)) {
                logger.info("Found by identity " + identity + ": " + item);
                return item;
            }
        }
        logger.warning("Not found by identity: " + identity);
        return null;
    }

    public boolean containsIdentity(Object identity) {
        return findByIdentity(identity) != null;
    }

    @SuppressWarnings({ "rawtypes", "unchecked" })
    public List<T> sortByIdentity(String order) {
        List<T> sorted = getAll();
        Comparator<T> comparator = (o1, o2) -> {
            Object id1 = identityExtractor.extract(o1);
            Object id2 = identityExtractor.extract(o2);
            if (id1 == null && id2 == null) return 0;
            if (id1 == null) return -1;
            if (id2 == null) return 1;
            if (id1 instanceof Comparable && id2 instanceof Comparable) {
                return ((Comparable) id1).compareTo(id2);
            }
            return id1.toString().compareTo(id2.toString());
        };
        if ("desc".equalsIgnoreCase(order)) {
            comparator = comparator.reversed();
        }
        Collections.sort(sorted, comparator);
        logger.info("Sorted by identity, order=" + order + ", size=" + sorted.size());
        return sorted;
    }
}
