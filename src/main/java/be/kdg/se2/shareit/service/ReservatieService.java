package be.kdg.se2.shareit.service;


import be.kdg.se2.shareit.domain.reservatie.Reservatie;
import be.kdg.se2.shareit.domain.reservatie.ReservatieStatus;
import be.kdg.se2.shareit.persistence.ReservatieRepository;

import java.time.LocalDate;
import java.util.List;

/**
 * Created by jan on 3/12/2016.
 */

public class ReservatieService {
	private ReservatieRepository reservatieRepository;

	public ReservatieService(ReservatieRepository reservatieRepository) {
		this.reservatieRepository = reservatieRepository;;
	}

	public List<Reservatie> geefAfhaalbareReservaties(String aanbiederId, String ontlenerId, LocalDate date) {
		return reservatieRepository.geefAfhaalbareReservaties( aanbiederId,  ontlenerId,  date);
	}

	public void registreerAfhaling(long reservatieId) {
		Reservatie reservatie = reservatieRepository.readReservatie(reservatieId);

		reservatie.addStatus(ReservatieStatus.Type.AFGEHAALD);

		reservatieRepository.updateReservatie(reservatie);
	}

	public void add(Reservatie rsv) {
		reservatieRepository.insert(rsv.getReservatieId(),rsv);
	}

	public Reservatie getReservatie(long reservatieId) {
		return reservatieRepository.readReservatie(reservatieId);
	}

}

