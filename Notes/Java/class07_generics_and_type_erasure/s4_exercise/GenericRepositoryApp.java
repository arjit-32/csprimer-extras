package class07_generics_and_type_erasure.s4_exercise;

import java.util.*;

/**
 * GenericRepositoryApp — Complete Solution for Class 6 Capstone Exercise.
 */
public class GenericRepositoryApp {

    // Bounded interface
    public interface Identifiable<ID extends Comparable<ID>> {
        ID getId();
    }

    // Generic Repository Contract
    public interface Repository<T extends Identifiable<ID>, ID extends Comparable<ID>> {
        void save(T entity);
        Optional<T> findById(ID id);
        List<T> findAll();
        void copyAllTo(List<? super T> destination); // PECS rule
    }

    // In-memory implementation
    public static class InMemoryRepository<T extends Identifiable<ID>, ID extends Comparable<ID>> 
            implements Repository<T, ID> {

        private final Map<ID, T> storage = new LinkedHashMap<>();

        @Override
        public void save(T entity) {
            storage.put(entity.getId(), entity);
        }

        @Override
        public Optional<T> findById(ID id) {
            return Optional.ofNullable(storage.get(id));
        }

        @Override
        public List<T> findAll() {
            return new ArrayList<>(storage.values());
        }

        @Override
        public void copyAllTo(List<? super T> destination) {
            destination.addAll(storage.values());
        }
    }

    // Concrete Domain Entity
    public static class User implements Identifiable<Long> {
        private final Long id;
        private final String username;
        private final String email;

        public User(Long id, String username, String email) {
            this.id = id;
            this.username = username;
            this.email = email;
        }

        @Override
        public Long getId() { return id; }

        @Override
        public String toString() {
            return "User{id=" + id + ", username='" + username + "', email='" + email + "'}";
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Generic In-Memory Entity Repository ===");

        Repository<User, Long> userRepo = new InMemoryRepository<>();

        userRepo.save(new User(1L, "alice", "alice@example.com"));
        userRepo.save(new User(2L, "bob", "bob@example.com"));
        userRepo.save(new User(3L, "charlie", "charlie@example.com"));

        System.out.println("All users:");
        userRepo.findAll().forEach(u -> System.out.println("  " + u));

        System.out.println("\nQuerying User ID 2:");
        userRepo.findById(2L).ifPresentOrElse(
            u -> System.out.println("Found: " + u),
            () -> System.out.println("User not found")
        );

        System.out.println("\nTesting PECS copyAllTo into List<Object>:");
        List<Object> backupList = new ArrayList<>();
        userRepo.copyAllTo(backupList);
        System.out.println("Backup list contains " + backupList.size() + " items.");
    }
}
