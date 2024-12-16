package be.kdg.se2.shareit.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Alexander Van Puyenbroeck
 * 16/12/2024
 * 23
 * 58
 */
@Configuration
public class Config {

    @Bean
    public ShareItFactory.TransactieFactory transactieFactory() {
        return new ShareItFactory.TransactieFactory();
    }

    @Bean
    public ShareItFactory.ReservatieFactory reservatieFactory() {
        return new ShareItFactory.ReservatieFactory();
    }
}
