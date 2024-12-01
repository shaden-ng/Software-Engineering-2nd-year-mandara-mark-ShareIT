package be.kdg.se2.shareit.controller;

import be.kdg.se2.shareit.domain.reservatie.Reservatie;
import be.kdg.se2.shareit.service.ReservatieService;

import java.time.LocalDate;
import java.util.List;

/**
 * Created by jan on 3/12/2016.
 */

public class ReservatieController {

    private final ReservatieService reservatieService;


    public ReservatieController(ReservatieService reservatieService) {
        this.reservatieService = reservatieService;
    }

    public List<Reservatie> geefAfhaalbareReservaties(String aanbieder, String ontlener, LocalDate datum) {
        return reservatieService.geefAfhaalbareReservaties(aanbieder, ontlener, datum);
    }

    public void registreerAfhaling(long reservatieId) {
        reservatieService.registreerAfhaling(reservatieId);
    }

    public Reservatie getReservatie(long reservatieId) {
        return reservatieService.getReservatie(reservatieId);
    }
}
