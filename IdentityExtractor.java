@FunctionalInterface
public interface IdentityExtractor<T> {
    Object extract(T obj);
}
