package be.kdg.shareIt.domain.transaction;

import be.kdg.shareIt.domain.util.QrCode;

import java.time.LocalDate;
import java.time.LocalTime;

public class Return extends Transaction {
    private String damageDescription;

    public Return(LocalDate date, LocalTime time, QrCode qrCode, String damageDescription) {
        super(date, time, qrCode);
        this.damageDescription = damageDescription;
    }
}
