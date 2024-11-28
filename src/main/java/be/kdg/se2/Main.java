package be.kdg.se2;

import be.kdg.se2.shareit.configuration.DataLoader;
import be.kdg.se2.shareit.configuration.ShareItFactory;

import java.time.LocalDate;

public class Main {
	public static void main(String[] args) {
		ShareItFactory shareIt = new ShareItFactory();
		DataLoader.loadReservations(shareIt.getReservatieService());
		System.out.println("Afhaalbare reservaties: " + shareIt.getReservatieController().geefAfhaalbareReservaties("Eveline",
			"Diederik",
			LocalDate.of(2024, 12, 15)));
	}
}