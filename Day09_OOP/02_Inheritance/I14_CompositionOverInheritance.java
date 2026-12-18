import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class I14_CompositionOverInheritance {
    // Using composition avoids the fragile base-class double-counting bug
    static class InstrumentedSet<E> {
        private final Set<E> set;
        private int addCount = 0;

        InstrumentedSet(Set<E> set) {
            this.set = set;
        }

        boolean add(E item) {
            addCount++;
            return set.add(item);
        }

        boolean addAll(Collection<? extends E> items) {
            addCount += items.size();
            return set.addAll(items);
        }

        int getAddCount() {
            return addCount;
        }
    }

    public static void main(String[] args) {
        InstrumentedSet<String> s = new InstrumentedSet<>(new HashSet<>());
        s.addAll(List.of("Java", "DSA", "OOP"));
        System.out.println("Accurate addCount (expected 3): " + s.getAddCount());
    }
}
