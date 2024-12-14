package be.kdg.se2.shareit.persistence;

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
    private final Map<Integer, GereedschapSet> gereedschapSets = new HashMap<>();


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
        return gereedschapsMap.values().stream()
                .filter(gereedschap -> gereedschap.getId() == id)
                .findFirst().orElse(null);
    }

    public void insertGereedschapSet(int id, GereedschapSet zaagkit) {
        gereedschapSets.put(id, zaagkit);
    }

    public GereedschapSet readGereedschapSetById(int id) {
        return gereedschapSets.get(id);
    }

    public Map<UUID, GereedschapType> getGereedschapTypes() {
        return new HashMap<>(gereedschapTypes);
    }

    public Map<Integer, Gereedschap> getGereedschappen() {
        return new HashMap<>(gereedschapsMap);
    }

    public Map<Integer, GereedschapSet> getGereedschapSets() {
        return new HashMap<>(gereedschapSets);
    }

    public String getGereedschapSetsAndGereedschap() {
        StringBuilder builder = new StringBuilder();

        // Itereer door alle GereedschapSets in de repository
        gereedschapSets.values().forEach(gereedschapSet -> {
            // Voeg details van de GereedschapSet toe
            builder.append("GereedschapSet ID: ").append(gereedschapSet.getId()).append("\n");
            builder.append("Gereedschappen in de set:\n");

            if (gereedschapSet == null || gereedschapSet.getGereedschappen().isEmpty()) {
                builder.append("  - Geen gereedschappen in deze set\n");
            } else {
                gereedschapSet.getGereedschappen().forEach(gereedschap -> {
                    if (gereedschap instanceof Gereedschap) { // Controleer expliciet of gereedschap het juiste type is.
                        builder.append("  - Gereedschap ID: ").append(((Gereedschap) gereedschap).getId()).append("\n");
                    } else {
                        builder.append("  - Ongeldig gereedschap gevonden\n");
                    }
                });
            }

            builder.append("\n"); // Voeg een scheiding toe tussen GereedschapSets
        });

        return builder.toString();
    }


}
