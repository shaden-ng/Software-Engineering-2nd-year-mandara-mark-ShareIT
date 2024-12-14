package be.kdg.se2.shareit.domain.gereedschap;

import java.util.ArrayList;
import java.util.List;

/**
 * Alexander Van Puyenbroeck
 * 14/12/2024
 * 15
 * 23
 */
public class GereedschapEventPublisher {
    private final List<GereedschapEventListener> listeners = new ArrayList<>();

    public void subscribe(GereedschapEventListener listener) {
        listeners.add(listener);
    }

    public void publishEvent(String message) {
        listeners.forEach(listener -> listener.onEvent(message));
    }
}
