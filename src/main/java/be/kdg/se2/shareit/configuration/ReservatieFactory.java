package be.kdg.se2.shareit.configuration;

import be.kdg.se2.shareit.domain.reservatie.Reservatie;

/**
 * Alexander Van Puyenbroeck
 * 17/12/2024
 * 20
 * 00
 */
public class ReservatieFactory {
    public Reservatie createNewReservatie() {
        return new Reservatie();
    }
}
