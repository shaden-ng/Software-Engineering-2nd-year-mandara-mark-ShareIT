package be.kdg.se2.shareit.service;

import be.kdg.se2.shareit.domain.gebruiker.Gebruiker;
import be.kdg.se2.shareit.domain.reservatie.Reservatie;
import be.kdg.se2.shareit.domain.reservatie.ReservatieStatus;
import be.kdg.se2.shareit.domain.transactie.Transactie;
import be.kdg.se2.shareit.persistence.TransactieRepository;

import java.util.List;

public class TransactieService {
    private TransactieRepository transactieRepository;

    public TransactieService(TransactieRepository transactieRepository) {
        this.transactieRepository = transactieRepository;
    }

    public void registreerAfhaling(Reservatie reservatie) {
        Gebruiker aanbieder = reservatie.getAanbieder();
        Gebruiker ontlener = reservatie.getOntlener();

        Transactie transactie = new Transactie(ontlener, aanbieder);
        transactie.addReservatieTransacties(reservatie, ReservatieStatus.Type.AFGEHAALD);

        // ontlener betaalt waarborg
        // aanbieder ontvangt waarborg

        // ontlener betaalt prijs
        // aanbieder ontvangt prijs

        transactieRepository.insert(transactie.getId(), transactie);
    }

    public List<Transactie> getAllTransacties() {
        return transactieRepository.readAllTransacties();
    }
}
