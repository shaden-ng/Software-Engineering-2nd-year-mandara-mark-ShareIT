package be.kdg.se2.shareit.persistence;

import be.kdg.se2.shareit.domain.CustomExceptions.ItemNotFoundException;
import be.kdg.se2.shareit.domain.gereedschap.Gereedschap;
import be.kdg.se2.shareit.domain.gereedschap.GereedschapSet;
import be.kdg.se2.shareit.domain.gereedschap.GereedschapType;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Alexander Van Puyenbroeck
 * 13/12/2024
 * 18
 * 53
 */
@Repository
public class GereedschapRepository {
    private final Map<Integer, Gereedschap> gereedschapsMap = new HashMap<>();
    private final Map<UUID, GereedschapType> gereedschapTypes = new HashMap<>();


    public void insertType(GereedschapType gereedschapType) {
        gereedschapTypes.put(gereedschapType.getId(), gereedschapType);
    }

    public GereedschapType readGereedschapTypeByName(String name) {
        return gereedschapTypes.values().stream()
                .filter(gereedschapType -> gereedschapType.getNaam().equalsIgnoreCase(name))
                .findFirst().orElse(null);
    }

    public void insertGereedschap(int id, Gereedschap gereedschap) {
        gereedschapsMap.put(id, gereedschap);
    }

    public Gereedschap readGereedschapById(int id) {
        Gereedschap ger =  gereedschapsMap.values().stream()
                .filter(gereedschap -> gereedschap.getId() == id)
                .findFirst().orElse(null);
        if (ger == null) {
            throw new ItemNotFoundException("Gereedschap met ID " + id + " bestaat niet.");
        }
        return ger;
    }

    public void insertGereedschapSet(int id, GereedschapSet zaagkit) {
        gereedschapsMap.put(id, zaagkit);
    }

    public GereedschapSet readGereedschapSetById(int id) {
        GereedschapSet set = gereedschapsMap.values().stream()
                .filter(gereedschap -> gereedschap.getId() == id)
                .findFirst()
                .map(gereedschap -> (GereedschapSet) gereedschap)
                .orElse(null);
        if (set == null) {
            throw new ItemNotFoundException("Gereedschapset met ID " + id + " bestaat niet.");
        }
        return set;
    }

    public Map<UUID, GereedschapType> getGereedschapTypes() {
        return new HashMap<>(gereedschapTypes);
    }

    public Map<Integer, Gereedschap> getGereedschappen() {
        return new HashMap<>(gereedschapsMap);
    }

    public Map<Integer, GereedschapSet> getGereedschapSets() {
        return new HashMap<>(gereedschapsMap.entrySet().stream()
                .filter(entry -> entry.getValue() instanceof GereedschapSet)
                .collect(Collectors.toMap(Map.Entry::getKey, entry -> (GereedschapSet) entry.getValue())));
    }

    public String getGereedschappenDetails() {
        StringBuilder builder = new StringBuilder();
        gereedschapsMap.values().forEach(gereedschap -> {
            builder.append(gereedschap.toString()).append("\n");
        });
        return builder.toString();
    }
}
