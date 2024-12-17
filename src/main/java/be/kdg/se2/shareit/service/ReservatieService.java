package be.kdg.se2.shareit.service;


import be.kdg.se2.shareit.domain.gebruiker.Deelnemer;
import be.kdg.se2.shareit.domain.reservatie.Reservatie;
import be.kdg.se2.shareit.domain.reservatie.ReservatieStatus;
import be.kdg.se2.shareit.persistence.ReservatieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

/**
 * Created by jan on 3/12/2016.
 */

@Service
public class ReservatieService {
    private final ReservatieRepository reservatieRepository;

    @Autowired
    public ReservatieService(ReservatieRepository reservatieRepository) {
        this.reservatieRepository = reservatieRepository;
    }

    public List<Reservatie> geefAfhaalbareReservaties(String aanbiederId, String ontlenerId, LocalDate date) {
        return reservatieRepository.geefAfhaalbareReservaties(aanbiederId, ontlenerId, date);
    }

    public void registreerAfhaling(Reservatie reservatie) {
        long waarborg = reservatie.getWaarborg();
        long prijs = reservatie.getPrijs();

        Deelnemer ontlener = reservatie.getOntlener();
        Deelnemer aanbieder = reservatie.getAanbieder();

        ontlener.setSharepoints(ontlener.getSharepoints() - waarborg - prijs);
        aanbieder.setSharepoints(aanbieder.getSharepoints() + waarborg + prijs);

        reservatie.setOntlener(ontlener);
        reservatie.setAanbieder(aanbieder);

        reservatie.addStatus(ReservatieStatus.Type.AFGEHAALD);

        reservatieRepository.updateReservatie(reservatie);
    }

    public void add(Reservatie rsv) {
        reservatieRepository.insert(rsv.getReservatieId(), rsv);
    }

    public Reservatie getReservatie(int reservatieId) {
        return reservatieRepository.readReservatie(reservatieId);
    }

    public List<Deelnemer> getDeelnemersOfReservatie(int reservatieId) {
        return Stream.of(
                reservatieRepository.readReservatie(reservatieId).getOntlener(),
                reservatieRepository.readReservatie(reservatieId).getAanbieder()
		).toList();
    }

    public Map<Integer, Reservatie> getAlleReservaties() {
        return reservatieRepository.readAllReservaties();
    }

    public List<Reservatie> geefAlleAfhaalbareReservaties(LocalDate datum) {
        return reservatieRepository.geefAlleAfhaalbareReservaties(datum);
    }
}

