package be.kdg.se2.shareit.persistence;

import be.kdg.se2.shareit.domain.gebruiker.Deelnemer;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.logging.Logger;

/**
 * Alexander Van Puyenbroeck
 * 13/12/2024
 * 18
 * 52
 */

@Repository
public class DeelnemerRepository {
    private final Map<UUID, Deelnemer> deelnemers = new HashMap<>();

    // Voeg een deelnemer toe aan de map
    public void insert(UUID id, Deelnemer deelnemer) {
        deelnemers.put(id, deelnemer);
    }

    // Haal een deelnemer op op basis van naam
    public Deelnemer readDeelnemer(String name) {
        return deelnemers.values().stream()
                .filter(deelnemer -> deelnemer.getLogin().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    // Haal alle deelnemers op als een collectie
    public Collection<Deelnemer> readAllDeelnemers() {
        return deelnemers.values();
    }

    // Haal het aantal deelnemers op
    public long count() {
        return deelnemers.size();
    }

}
