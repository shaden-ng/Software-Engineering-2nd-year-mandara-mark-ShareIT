package be.kdg.se2.shareit.controller;

import be.kdg.se2.shareit.domain.gebruiker.Deelnemer;
import be.kdg.se2.shareit.domain.reservatie.Reservatie;
import be.kdg.se2.shareit.service.ReservatieService;
import be.kdg.se2.shareit.service.TransactieService;

import java.time.LocalDate;
import java.util.List;

/**
 * Created by jan on 3/12/2016.
 */

public class ReservatieController {

    private final ReservatieService reservatieService;
    private final TransactieService transactieService;


    public ReservatieController(ReservatieService reservatieService, TransactieService transactieService) {
        this.reservatieService = reservatieService;
        this.transactieService = transactieService;
    }

    public List<Reservatie> geefAfhaalbareReservaties(String aanbieder, String ontlener, LocalDate datum) {
        return reservatieService.geefAfhaalbareReservaties(aanbieder, ontlener, datum);
    }

    public void registreerAfhaling(long reservatieId) {
        Reservatie reservatie = reservatieService.getReservatie(reservatieId);

        reservatieService.registreerAfhaling(reservatie);
        transactieService.registreerAfhaling(reservatie);
    }

    public void registreerAnnulatie(Long reservatieId, boolean doorAanbieder) {
        Reservatie reservatie = reservatieService.getReservatie(reservatieId);

        if (doorAanbieder && !reservatie.isAnnuleerbaarDoorAanbieder()) {
            throw new IllegalStateException("Deze reservatie kan niet door de aanbieder worden geannuleerd.");
        }
        if (!doorAanbieder && !reservatie.isAnnuleerbaarDoorOntlener()) {
            throw new IllegalStateException("Deze reservatie kan niet door de ontlener worden geannuleerd.");
        }

        reservatieService.registreerAnnulatie(reservatie, doorAanbieder);
        transactieService.registreerAnnulatie(reservatie, doorAanbieder);
    }

    public Reservatie getReservatie(Long reservatieId) {
        return reservatieService.getReservatie(reservatieId);
    }

    public List<Deelnemer> getDeelnemersOfReservatie(long reservatieId) {
        return reservatieService.getDeelnemersOfReservatie(reservatieId);
    }
}
