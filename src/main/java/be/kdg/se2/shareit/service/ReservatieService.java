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
//        if (!reservatie.isAfhaalbaar(LocalDate.now())) {
//            throw new IllegalStateException("De reservatie is niet afhaalbaar.");
//        }

        long waarborg = reservatie.getWaarborg();
        long prijs = reservatie.getPrijs();

        Deelnemer ontlener = reservatie.getOntlener();
        Deelnemer aanbieder = reservatie.getAanbieder();

        ontlener.setSharepoints(ontlener.getSharepoints() - waarborg - prijs);
        aanbieder.setSharepoints(aanbieder.getSharepoints() + waarborg + prijs);

        reservatie.addStatus(ReservatieStatus.Type.AFGEHAALD);

        reservatieRepository.updateReservatie(reservatie);
    }

    public void registreerAnnulatie(Reservatie reservatie, boolean doorAanbieder) {
        if (doorAanbieder && !reservatie.isAnnuleerbaarDoorAanbieder()) {
            throw new IllegalStateException("De reservatie kan niet door de aanbieder worden geannuleerd.");
        }
        if (!doorAanbieder && !reservatie.isAnnuleerbaarDoorOntlener()) {
            throw new IllegalStateException("De reservatie kan niet door de ontlener worden geannuleerd.");
        }

        long verbrekingsvergoeding = reservatie.getAnnulatieVergoeding();

        Deelnemer ontlener = reservatie.getOntlener();
        Deelnemer aanbieder = reservatie.getAanbieder();

        if (doorAanbieder) {
            aanbieder.setSharepoints(aanbieder.getSharepoints() - verbrekingsvergoeding);
            ontlener.setSharepoints(ontlener.getSharepoints() + verbrekingsvergoeding);
            reservatie.addStatus(ReservatieStatus.Type.ANNULATIE_AANBIEDER);
        } else {
            ontlener.setSharepoints(ontlener.getSharepoints() - verbrekingsvergoeding);
            aanbieder.setSharepoints(aanbieder.getSharepoints() + verbrekingsvergoeding);
            reservatie.addStatus(ReservatieStatus.Type.ANNULATIE_ONTLENER);
        }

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

