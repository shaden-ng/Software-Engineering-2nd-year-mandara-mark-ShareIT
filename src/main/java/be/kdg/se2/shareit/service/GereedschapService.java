package be.kdg.se2.shareit.service;

import be.kdg.se2.shareit.domain.gereedschap.Gereedschap;
import be.kdg.se2.shareit.domain.gereedschap.GereedschapSet;
import be.kdg.se2.shareit.domain.gereedschap.GereedschapType;
import be.kdg.se2.shareit.persistence.GereedschapRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Map;
import java.util.UUID;

/**
 * Alexander Van Puyenbroeck
 * 13/12/2024
 * 18
 * 46
 */

@Service
public class GereedschapService {
    private final GereedschapRepository gereedschapRepository;

    public GereedschapService(GereedschapRepository gereedschapRepository) {
        this.gereedschapRepository = gereedschapRepository;
    }

    public void addType(GereedschapType keukengereedschap) {
        gereedschapRepository.insertType(keukengereedschap);
    }

    public GereedschapType getGereedschapTypeByName(String name) {
        return gereedschapRepository.readGereedschapTypeByName(name);
    }

    public void addGereedschap(Gereedschap gereedschap) {
        gereedschapRepository.insertGereedschap(gereedschap.getId(), gereedschap);
    }

    public Gereedschap getGereedschapById(int id) {
        return gereedschapRepository.readGereedschapById(id);
    }

    public void addGereedschapSet(GereedschapSet zaagkit) {
        gereedschapRepository.insertGereedschapSet(zaagkit.getId(), zaagkit);
    }

    public GereedschapSet getGereedschapSetById(int id) {
        return gereedschapRepository.readGereedschapSetById(id);
    }

    public Map<UUID, GereedschapType> getAlleGereedschapTypes() {
        return gereedschapRepository.getGereedschapTypes();
    }

    public Map<Integer, Gereedschap> getAlleGereedschappen() {
        return gereedschapRepository.getGereedschappen();
    }

    public Map<Integer, GereedschapSet> getAlleGereedschapSets() {
        return gereedschapRepository.getGereedschapSets();
    }

    public String getAlleGereedschapSetsMetInhoud() {
        return gereedschapRepository.getGereedschapSetsAndGereedschap();
    }
}
