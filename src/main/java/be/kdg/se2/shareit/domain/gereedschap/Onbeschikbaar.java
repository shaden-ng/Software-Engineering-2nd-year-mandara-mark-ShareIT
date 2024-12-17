package be.kdg.se2.shareit.domain.gereedschap;

import java.time.LocalDate;

public class Onbeschikbaar implements GereedschapStatus {
    @Override
    public String getStatusNaam() {
        return "Onbeschikbaar";
    }

    @Override
    public void handleStatusChange(Gereedschap gereedschap) {
        gereedschap.setBeginDatum(LocalDate.now());
    }
}
