package be.kdg.se2.shareit.configuration;

import be.kdg.se2.shareit.controller.ReservatieController;
import be.kdg.se2.shareit.controller.TransactieController;
import be.kdg.se2.shareit.persistence.DeelnemerRepository;
import be.kdg.se2.shareit.persistence.GereedschapRepository;
import be.kdg.se2.shareit.persistence.ReservatieRepository;
import be.kdg.se2.shareit.persistence.TransactieRepository;
import be.kdg.se2.shareit.service.DeelnemerService;
import be.kdg.se2.shareit.service.GereedschapService;
import be.kdg.se2.shareit.service.ReservatieService;
import be.kdg.se2.shareit.service.TransactieService;

/**
 * Alexander Van Puyenbroeck
 * 13/12/2024
 * 18
 * 46
 */
public class ShareItFactory {
	private final ReservatieService reservatieService  = new ReservatieService(new ReservatieRepository());
	private final TransactieService transactieService = new TransactieService(new TransactieRepository());
	private final DeelnemerService deelnemerService = new DeelnemerService(new DeelnemerRepository());
	private final GereedschapService gereedschapService = new GereedschapService(new GereedschapRepository());

	private final ReservatieController reservatieController  = new ReservatieController(reservatieService, transactieService);
	private final TransactieController transactieController = new TransactieController(transactieService);


	public ReservatieController getReservatieController() {
		return reservatieController;
	}

	public TransactieController getTransactieController() {
		return transactieController;
	}

	public ReservatieService getReservatieService() {
		return reservatieService;
	}

	public DeelnemerService getDeelnemerService() {
		return deelnemerService;
	}

	public GereedschapService getGereedschapService() {
		return gereedschapService;
	}

    public DeelnemerService getGereedschapController() {
        return deelnemerService;
    }
}
