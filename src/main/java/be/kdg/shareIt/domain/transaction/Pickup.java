package be.kdg.shareIt.domain.transaction;

import be.kdg.shareIt.domain.util.QrCode;

import java.time.LocalDate;
import java.time.LocalTime;

public class Pickup extends Transaction {

    public Pickup(LocalDate date, LocalTime time, QrCode qrCode) {
        super(date, time, qrCode);
    }
}
