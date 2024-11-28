package be.kdg.se2.shareit.configuration;

import be.kdg.se2.shareit.controller.ReservatieController;
import be.kdg.se2.shareit.persistence.ReservatieRepository;
import be.kdg.se2.shareit.service.ReservatieService;

public class ShareItFactory {
	private final ReservatieRepository reservatieRepository= new ReservatieRepository();
	private final ReservatieService reservatieService  = new ReservatieService(new ReservatieRepository());
	private final ReservatieController reservatieController  = new ReservatieController(reservatieService);

	public ReservatieController getReservatieController() {
		return reservatieController;
	}

	public ReservatieService getReservatieService() {
		return reservatieService;
	}
}
