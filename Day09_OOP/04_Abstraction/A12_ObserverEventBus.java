import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class A12_ObserverEventBus {
    interface EventListener {
        void onEvent(String eventType, String payload);
    }

    static class EventBus {
        private final Map<String, List<EventListener>> subscribers = new HashMap<>();

        void subscribe(String eventType, EventListener listener) {
            subscribers.computeIfAbsent(eventType, ignored -> new ArrayList<>()).add(listener);
        }

        void publish(String eventType, String payload) {
            for (EventListener listener : subscribers.getOrDefault(eventType, List.of())) {
                listener.onEvent(eventType, payload);
            }
        }
    }

    public static void main(String[] args) {
        EventBus bus = new EventBus();
        bus.subscribe("ORDER_PLACED", (type, data) -> System.out.println("[Email] " + type + ": " + data));
        bus.subscribe("ORDER_PLACED", (type, data) -> System.out.println("[Inventory] Reserve items for " + data));

        bus.publish("ORDER_PLACED", "Order#1042");
    }
}
