package be.kdg.se2.shareit.configuration;

import be.kdg.se2.shareit.domain.gebruiker.Deelnemer;
import be.kdg.se2.shareit.domain.gereedschap.*;
import be.kdg.se2.shareit.domain.reservatie.Reservatie;
import be.kdg.se2.shareit.service.DeelnemerService;
import be.kdg.se2.shareit.service.GereedschapService;
import be.kdg.se2.shareit.service.ReservatieService;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataLoader {

	public void loadData(DeelnemerService deelnemerService, GereedschapService gereedschapService, ReservatieService reservatieService) {
		loadUsers(deelnemerService);
		loadGereedschapTypes(gereedschapService);
		loadGereedschappen(gereedschapService, deelnemerService);
		loadGereedschapSets(reservatieService, deelnemerService, gereedschapService);
		fillGereedschapSet(gereedschapService);
		loadReservaties(reservatieService, deelnemerService, gereedschapService);
	}

	public static void loadUsers(DeelnemerService deelnemerService) {
		Deelnemer eveline = new Deelnemer("Eveline", 1000);
		Deelnemer diederik = new Deelnemer("Diederik", 1000);
		deelnemerService.addDeelnemer(eveline);
		deelnemerService.addDeelnemer(diederik);
	}

	public static void loadGereedschapTypes(GereedschapService gereedschapService) {
		gereedschapService.addType(new GereedschapType("Keukengereedschap", 60));
		gereedschapService.addType(new GereedschapType("Bouwgereedschap", 40));
		gereedschapService.addType(new GereedschapType("Tuingereedschap", 50));
		gereedschapService.addType(new GereedschapType("Werkkleding", 5));
		gereedschapService.addType(new GereedschapType("Geluidsinstallatie", 400));
		gereedschapService.addType(new GereedschapType("Lichtinstallatie", 150));
	}

	public static void loadGereedschappen(GereedschapService gereedschapService, DeelnemerService deelnemerService) {
		// Zorg ervoor dat deelnemers en gereedschapstypes al geladen zijn;
		Deelnemer eveline = deelnemerService.getDeelnemerByName("Eveline");
		Deelnemer diederik = deelnemerService.getDeelnemerByName("Diederik");

		GereedschapType tuingereedschap = gereedschapService.getGereedschapTypeByName("Tuingereedschap");
		GereedschapType werkkleding = gereedschapService.getGereedschapTypeByName("Werkkleding");
		GereedschapType keukenGereedschap = gereedschapService.getGereedschapTypeByName("Keukengereedschap");
		GereedschapType bouwgereedschap = gereedschapService.getGereedschapTypeByName("Bouwgereedschap");
		GereedschapType geluidsinstallatie = gereedschapService.getGereedschapTypeByName("Geluidsinstallatie");
		GereedschapType lichtinstallatie = gereedschapService.getGereedschapTypeByName("Lichtinstallatie");

		gereedschapService.addGereedschap(new EnkelGereedschap(1, eveline, tuingereedschap, "Kettingzaag", 10));
		gereedschapService.addGereedschap(new EnkelGereedschap(2, eveline, werkkleding, "Zaagbroek", 2));
		gereedschapService.addGereedschap(new EnkelGereedschap(3, eveline, werkkleding, "Veiligheidshelm", 1));
		gereedschapService.addGereedschap(new EnkelGereedschap(4, eveline, tuingereedschap, "Kettingzaag2", 10));
		gereedschapService.addGereedschap(new EnkelGereedschap(5, eveline, keukenGereedschap, "Keukenrobot", 15));
		gereedschapService.addGereedschap(new EnkelGereedschap(6, eveline, bouwgereedschap, "Klopboormachine", 15));
		gereedschapService.addGereedschap(new EnkelGereedschap(7, diederik, geluidsinstallatie, "PA Seismic", 200));
		gereedschapService.addGereedschap(new EnkelGereedschap(8, diederik, lichtinstallatie, "Black Strobo Magic", 200));
		gereedschapService.addGereedschap(new EnkelGereedschap(9, eveline, tuingereedschap, "Zaagkit", 10));
	}

	public static void loadGereedschapSets(ReservatieService reservatieService, DeelnemerService deelnemerService, GereedschapService gereedschapService) {
		Deelnemer eveline = deelnemerService.getDeelnemerByName("Eveline");
		GereedschapType tuingereedschap = gereedschapService.getGereedschapTypeByName("Tuingereedschap");

		GereedschapSet zaagkit = new GereedschapSet(9, eveline, tuingereedschap, "Zaagkit");
		gereedschapService.addGereedschapSet(zaagkit);
	}

	public static void fillGereedschapSet(GereedschapService gereedschapService) {
		GereedschapSet gereedschapSet = gereedschapService.getGereedschapSetById(9);
		gereedschapSet.add(gereedschapService.getGereedschapById(1));
		gereedschapSet.add(gereedschapService.getGereedschapById(2));
		gereedschapSet.add(gereedschapService.getGereedschapById(3));
	}

	public static void loadReservaties(ReservatieService reservatieService, DeelnemerService deelnemerService, GereedschapService gereedschapService) {
		reservatieService.add(new Reservatie(10, deelnemerService.getDeelnemerByName("Eveline"),
				gereedschapService.getGereedschapById(7), LocalDate.of(2024, 12, 30), LocalDate.of(2025, 1, 1)));

		reservatieService.add(new Reservatie(1, deelnemerService.getDeelnemerByName("Diederik"),
				gereedschapService.getGereedschapById(9), LocalDate.of(2024, 12, 15), LocalDate.of(2024, 12, 18)));

		reservatieService.add(new Reservatie(2, deelnemerService.getDeelnemerByName("Diederik"),
				gereedschapService.getGereedschapById(4), LocalDate.of(2024, 12, 15), LocalDate.of(2024, 12, 19)));

		reservatieService.add(new Reservatie(3, deelnemerService.getDeelnemerByName("Diederik"),
				gereedschapService.getGereedschapById(5), LocalDate.of(2024, 12, 17), LocalDate.of(2024, 12, 19)));
	}
}
