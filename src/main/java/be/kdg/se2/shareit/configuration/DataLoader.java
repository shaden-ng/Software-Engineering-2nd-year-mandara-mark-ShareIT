package be.kdg.se2.shareit.configuration;

import be.kdg.se2.shareit.domain.gebruiker.Deelnemer;
import be.kdg.se2.shareit.domain.gereedschap.*;
import be.kdg.se2.shareit.domain.reservatie.Reservatie;
import be.kdg.se2.shareit.service.ReservatieService;

import java.time.LocalDate;

public class DataLoader {
	public static void loadReservations(ReservatieService reservatie){
		Deelnemer eveline = new Deelnemer("Eveline", 1000);
		Deelnemer diederik = new Deelnemer("Diederik", 1000);

		GereedschapType keukenGereedschap = new GereedschapType("Keukengereedschap", 60);
		GereedschapType elektrischGereedschap = new GereedschapType("Elektrisch gereedschap", 40);
		GereedschapType geluidsinstallatie = new GereedschapType("geluidsinstallatie", 400);
		GereedschapType lichtinstallatie = new GereedschapType("lichtinstallatie", 150);
		Gereedschap kettingzaag = new EnkelGereedschap(1,eveline, elektrischGereedschap,"kettingzaag",10);
		Gereedschap klopboormachine = new EnkelGereedschap(2,eveline, elektrischGereedschap,"klopboormachine",20);
		Gereedschap keukenrobot = new EnkelGereedschap(3,eveline, keukenGereedschap,"keukenrobot",15);
		Gereedschap paSeismic = new EnkelGereedschap(4,diederik, geluidsinstallatie,"PA Seismic",200);
		Gereedschap blackStroboMagic = new EnkelGereedschap(5,diederik, lichtinstallatie,"Black Strobo Magic",50);

		reservatie.add(new Reservatie(1, diederik, kettingzaag, LocalDate.of(2024, 12, 15), LocalDate.of(2024, 12, 17)));
		reservatie.add(new Reservatie(2, diederik, klopboormachine, LocalDate.of(2024, 12, 15), LocalDate.of(2024, 12, 18)));
		reservatie.add(new Reservatie(3, diederik, keukenrobot, LocalDate.of(2024, 12, 18), LocalDate.of(2024, 12, 16)));
		reservatie.add(new Reservatie(4, eveline, paSeismic, LocalDate.of(2024, 12, 30), LocalDate.of(2025, 1, 1)));
	}
}
