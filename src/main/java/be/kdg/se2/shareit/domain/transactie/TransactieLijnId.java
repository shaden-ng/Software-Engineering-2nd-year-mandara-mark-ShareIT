package be.kdg.se2.shareit.domain.transactie;

import java.util.UUID;

public record TransactieLijnId(UUID transactieId, int lijn) {
}
