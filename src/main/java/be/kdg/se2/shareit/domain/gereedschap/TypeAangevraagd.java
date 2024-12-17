package be.kdg.se2.shareit.domain.gereedschap;

import java.time.LocalDate;

public class TypeAangevraagd implements GereedschapStatus {
    @Override
    public String getStatusNaam() {
        return "TypeAangevraagd";
    }

    @Override
    public void handleStatusChange(Gereedschap gereedschap) {
        gereedschap.setBeginDatum(LocalDate.now());
    }
}
