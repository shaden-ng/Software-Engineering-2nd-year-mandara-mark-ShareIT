package be.kdg.se2.shareit.domain.gereedschap;

import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

/**
 * Alexander Van Puyenbroeck
 * 14/12/2024
 * 15
 * 26
 */

@Component
public class GereedschapTeKeurenEventListener implements ApplicationListener<GereedschapTeKeurenEvent> {

    @Override
    public void onApplicationEvent(GereedschapTeKeurenEvent event) {
        Gereedschap gereedschap = event.getGereedschap();
        // Notify the experts (hier kun je een echte mail of logica toevoegen)
        System.out.println("Experts verwittigd: Gereedschap " + gereedschap.getId() + " moet opnieuw gekeurd worden.");
    }
}
