package be.kdg.se2.shareit.configuration;

import be.kdg.se2.shareit.controller.ReservatieController;
import be.kdg.se2.shareit.controller.TransactieController;
import be.kdg.se2.shareit.domain.reservatie.Reservatie;
import be.kdg.se2.shareit.domain.transactie.Transactie;
import be.kdg.se2.shareit.domain.transactie.TransactieFactory;
import be.kdg.se2.shareit.persistence.DeelnemerRepository;
import be.kdg.se2.shareit.persistence.GereedschapRepository;
import be.kdg.se2.shareit.persistence.ReservatieRepository;
import be.kdg.se2.shareit.persistence.TransactieRepository;
import be.kdg.se2.shareit.service.DeelnemerService;
import be.kdg.se2.shareit.service.GereedschapService;
import be.kdg.se2.shareit.service.ReservatieService;
import be.kdg.se2.shareit.service.TransactieService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Alexander Van Puyenbroeck
 * 13/12/2024
 * 18
 * 46
 */

@Configuration
public class ShareItFactory {
	private final ReservatieService reservatieService  = new ReservatieService(new ReservatieRepository());
	private final TransactieService transactieService = new TransactieService(new TransactieRepository());
	private final DeelnemerService deelnemerService = new DeelnemerService(new DeelnemerRepository());
	private final GereedschapService gereedschapService = new GereedschapService(new GereedschapRepository());

	private final ReservatieController reservatieController  = new ReservatieController(reservatieService, transactieService);
	private final TransactieController transactieController = new TransactieController(transactieService);

	@Bean
	public ReservatieController getReservatieController() {
		return reservatieController;
	}

	@Bean
	public TransactieController getTransactieController() {
		return transactieController;
	}

	@Bean
	public ReservatieService getReservatieService() {
		return reservatieService;
	}

	@Bean
	public DeelnemerService getDeelnemerService() {
		return deelnemerService;
	}

	@Bean
	public GereedschapService getGereedschapService() {
		return gereedschapService;
	}

	@Bean
    public DeelnemerService getGereedschapController() {
        return deelnemerService;
    }

	@Bean
	public TransactieFactory getTransactieFactory() {
		return new TransactieFactory();
	}


	public static class TransactieFactory {
		public Transactie createTransactie() {
			return new Transactie();
		}
	}

	public static class ReservatieFactory {
		public Reservatie createReservatie() {
			return new Reservatie();
		}
	}
}
