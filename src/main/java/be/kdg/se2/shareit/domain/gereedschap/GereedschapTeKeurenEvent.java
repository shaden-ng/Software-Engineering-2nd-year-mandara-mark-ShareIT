package be.kdg.se2.shareit.domain.gereedschap;

import org.springframework.context.ApplicationEvent;

/**
 * Alexander Van Puyenbroeck
 * 14/12/2024
 * 15
 * 21
 */
public class GereedschapTeKeurenEvent extends ApplicationEvent {
    private final Gereedschap gereedschap;

    public GereedschapTeKeurenEvent(Object source, Gereedschap gereedschap) {
        super(source);
        this.gereedschap = gereedschap;
    }

    public Gereedschap getGereedschap() {
        return gereedschap;
    }
}

