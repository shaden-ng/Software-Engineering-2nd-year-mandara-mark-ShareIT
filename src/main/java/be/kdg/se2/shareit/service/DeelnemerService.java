package be.kdg.se2.shareit.service;

import be.kdg.se2.shareit.domain.gebruiker.Deelnemer;
import be.kdg.se2.shareit.persistence.DeelnemerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Map;

/**
 * Alexander Van Puyenbroeck
 * 13/12/2024
 * 18
 * 46
 */

@Service
public class DeelnemerService {
    private final DeelnemerRepository deelnemerRepository;

    @Autowired
    public DeelnemerService(DeelnemerRepository deelnemerRepository) {
        this.deelnemerRepository = deelnemerRepository;
    }

    public void addDeelnemer(Deelnemer deelnemer) {
        deelnemerRepository.insert(deelnemer.getId(), deelnemer);
    }

    public Deelnemer getDeelnemerByName(String name) {
        return deelnemerRepository.readDeelnemer(name);
    }

    public Collection<Deelnemer> getAlleDeelnemers() {
        return deelnemerRepository.readAllDeelnemers();
    }

    public long getAantalDeelnemers() {
        return deelnemerRepository.readAllDeelnemers().size();
    }

    public Deelnemer getDeelnemer(String arg0) {
        return deelnemerRepository.readDeelnemer(arg0);
    }
}
