package be.kdg.se2;

import be.kdg.se2.shareit.configuration.DataLoader;
import be.kdg.se2.shareit.configuration.ShareItFactory;
import be.kdg.se2.shareit.domain.gereedschap.GereedschapSet;
import be.kdg.se2.shareit.domain.reservatie.Reservatie;
import be.kdg.se2.shareit.domain.reservatie.ReservatieStatus;
import be.kdg.se2.shareit.domain.transactie.Transactie;

import javax.xml.crypto.dsig.TransformService;
import java.time.LocalDate;

public class Main {
	public static void main(String[] args) {
		ShareItFactory shareIt = new ShareItFactory();
		DataLoader.loadReservations(shareIt.getReservatieService());

		System.out.println("Afhaalbare reservaties: " + shareIt.getReservatieController().geefAfhaalbareReservaties("Eveline",
			"Diederik",
			LocalDate.of(2024, 12, 15)));


		System.out.println(shareIt.getReservatieController().getReservatie(1));

		shareIt.getReservatieController().registreerAfhaling(1);
		System.out.println("Afhaling Geregistreerd");

		System.out.println(shareIt.getReservatieController().getReservatie(1));

		Reservatie reservatie = shareIt.getReservatieController().getReservatie(1);
//		GereedschapSet gereedschapSet = shareIt.getReservatieController().
		System.out.println(reservatie.getPrijs());
		System.out.println(reservatie.getAnnulatieVergoeding());
		System.out.println();
	}
}