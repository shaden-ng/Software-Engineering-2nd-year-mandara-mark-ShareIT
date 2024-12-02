package be.kdg.se2.shareit.configuration;

import be.kdg.se2.shareit.controller.ReservatieController;
import be.kdg.se2.shareit.controller.TransactieController;
import be.kdg.se2.shareit.persistence.ReservatieRepository;
import be.kdg.se2.shareit.persistence.TransactieRepository;
import be.kdg.se2.shareit.service.ReservatieService;
import be.kdg.se2.shareit.service.TransactieService;

public class ShareItFactory {
	private final ReservatieRepository reservatieRepository= new ReservatieRepository();

	private final ReservatieService reservatieService  = new ReservatieService(new ReservatieRepository());
	private final TransactieService transactieService = new TransactieService(new TransactieRepository());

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
}
