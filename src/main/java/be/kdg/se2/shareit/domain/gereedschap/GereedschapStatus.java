package be.kdg.se2.shareit.domain.gereedschap;

import java.time.LocalDate;


public interface GereedschapStatus {
    String getStatusNaam();
    void handleStatusChange(Gereedschap gereedschap);
}
