package be.kdg.se2.shareit.domain.gereedschap;

import java.time.LocalDate;

public class Afgekeurd implements GereedschapStatus {
    @Override
    public String getStatusNaam() {
        return "Afgekeurd";
    }

    @Override
    public void handleStatusChange(Gereedschap gereedschap) {
        gereedschap.setBeginDatum(LocalDate.now());
    }
}
