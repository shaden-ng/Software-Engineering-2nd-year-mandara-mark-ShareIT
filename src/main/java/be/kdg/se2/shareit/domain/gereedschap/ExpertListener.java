package be.kdg.se2.shareit.domain.gereedschap;

import org.springframework.stereotype.Component;

/**
 * Alexander Van Puyenbroeck
 * 14/12/2024
 * 15
 * 24
 */
@Component
public class ExpertListener implements GereedschapEventListener {
    @Override
    public void onEvent(String message) {
        System.out.println("Expert ontvangt bericht: " + message);
    }
}

