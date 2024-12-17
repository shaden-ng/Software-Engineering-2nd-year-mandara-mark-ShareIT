package be.kdg.se2.shareit.configuration;

import be.kdg.se2.shareit.domain.transactie.Transactie;

/**
 * Alexander Van Puyenbroeck
 * 16/12/2024
 * 23
 * 39
 */
public class TransactieFactory {
    public Transactie createTransactie() {
        return new Transactie();
    }
}
