import java.util.HashMap;
import java.util.Map;

public class E15_LruCacheEncapsulated {
    static class LRUCache {
        private static class Node {
            int key, val;
            Node prev, next;

            Node(int key, int val) {
                this.key = key;
                this.val = val;
            }
        }

        private final int capacity;
        private final Map<Integer, Node> map = new HashMap<>();
        private final Node head = new Node(0, 0);
        private final Node tail = new Node(0, 0);

        public LRUCache(int capacity) {
            this.capacity = capacity;
            head.next = tail;
            tail.prev = head;
        }

        public int get(int key) {
            Node node = map.get(key);
            if (node == null) {
                return -1;
            }
            remove(node);
            insertAfterHead(node);
            return node.val;
        }

        public void put(int key, int value) {
            if (capacity <= 0) {
                return;
            }
            Node existing = map.get(key);
            if (existing != null) {
                existing.val = value;
                remove(existing);
                insertAfterHead(existing);
                return;
            }
            if (map.size() == capacity) {
                Node lru = tail.prev;
                remove(lru);
                map.remove(lru.key);
            }
            Node fresh = new Node(key, value);
            map.put(key, fresh);
            insertAfterHead(fresh);
        }

        private void remove(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }

        private void insertAfterHead(Node node) {
            node.next = head.next;
            node.prev = head;
            head.next.prev = node;
            head.next = node;
        }
    }

    public static void main(String[] args) {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 10);
        cache.put(2, 20);
        System.out.println("get(1): " + cache.get(1));
        cache.put(3, 30); // evicts key 2
        System.out.println("get(2): " + cache.get(2));
        System.out.println("get(3): " + cache.get(3));
    }
}
