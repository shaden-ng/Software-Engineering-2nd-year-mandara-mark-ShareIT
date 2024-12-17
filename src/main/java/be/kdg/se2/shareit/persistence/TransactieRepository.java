package be.kdg.se2.shareit.persistence;

import be.kdg.se2.shareit.domain.transactie.Transactie;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Component
public class TransactieRepository {
    private final Map<UUID, Transactie> data = new HashMap<>();

    public List<Transactie> readAllTransacties() {
        return data.values().stream().toList();
    }

    public void insert(UUID id, Transactie transactie) {
        data.put(id, transactie);
    }
}
