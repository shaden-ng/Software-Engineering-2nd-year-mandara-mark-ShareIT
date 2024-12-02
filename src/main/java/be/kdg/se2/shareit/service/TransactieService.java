package be.kdg.se2.shareit.service;

import be.kdg.se2.shareit.domain.gebruiker.Gebruiker;
import be.kdg.se2.shareit.domain.reservatie.Reservatie;
import be.kdg.se2.shareit.domain.reservatie.ReservatieStatus;
import be.kdg.se2.shareit.domain.transactie.Transactie;
import be.kdg.se2.shareit.persistence.TransactieRepository;

import java.util.List;

public class TransactieService {
    private final TransactieRepository transactieRepository;

    public TransactieService(TransactieRepository transactieRepository) {
        this.transactieRepository = transactieRepository;
    }

    public void registreerAfhaling(Reservatie reservatie) {
        Gebruiker aanbieder = reservatie.getAanbieder();
        Gebruiker ontlener = reservatie.getOntlener();

        Transactie transactie = new Transactie(ontlener, aanbieder);
        transactie.addReservatieTransacties(reservatie, ReservatieStatus.Type.AFGEHAALD);


        transactieRepository.insert(transactie.getId(), transactie);
    }

    public void registreerAnnulatie(Reservatie reservatie, boolean doorAanbieder) {
        Gebruiker aanbieder = reservatie.getAanbieder();
        Gebruiker ontlener = reservatie.getOntlener();

        Transactie transactie = new Transactie(ontlener, aanbieder);
        transactie.addReservatieTransacties(reservatie, ReservatieStatus.Type.ANNULATIE_ONTLENER);

        transactieRepository.insert(transactie.getId(), transactie);
    }

    public List<Transactie> getAllTransacties() {
        return transactieRepository.readAllTransacties();
    }
}
