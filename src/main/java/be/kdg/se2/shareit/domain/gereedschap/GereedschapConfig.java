package be.kdg.se2.shareit.domain.gereedschap;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Alexander Van Puyenbroeck
 * 14/12/2024
 * 15
 * 22
 */
@Configuration
public class GereedschapConfig {

    @Bean
    public GereedschapStatus actief() {
        return new Actief();
    }

    @Bean
    public GereedschapStatus teKeuren() {
        return new TeKeuren();
    }
}
