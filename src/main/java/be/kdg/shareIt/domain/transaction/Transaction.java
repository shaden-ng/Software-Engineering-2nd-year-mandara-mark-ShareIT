package be.kdg.shareIt.domain.transaction;

import be.kdg.shareIt.domain.util.QrCode;

import java.time.LocalDate;
import java.time.LocalTime;

public class Transaction {
    private LocalDate date;
    private LocalTime time;
    private QrCode qrCode;


    public Transaction(LocalDate date, LocalTime time, QrCode qrCode) {
        this.date = date;
        this.time = time;
        this.qrCode = qrCode;
    }
}
