package be.kdg.se2.shareit.domain.gereedschap;

import java.time.LocalDate;

public class Actief implements GereedschapStatus {
    @Override
    public String getStatusNaam() {
        return "Actief";
    }

    @Override
    public void handleStatusChange(Gereedschap gereedschap) {
        System.out.println("Gereedschap is nu actief.");
        // Voorbeeld: stel de beginDatum in bij het activeren van het gereedschap
        gereedschap.setBeginDatum(LocalDate.now());
    }
}