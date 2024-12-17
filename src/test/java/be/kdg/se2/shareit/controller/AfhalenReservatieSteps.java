package be.kdg.se2.shareit.controller;

import be.kdg.se2.shareit.configuration.DataLoader;
import be.kdg.se2.shareit.configuration.ShareItFactory;
import be.kdg.se2.shareit.domain.reservatie.Reservatie;
import be.kdg.se2.shareit.domain.reservatie.ReservatieStatus;
import be.kdg.se2.shareit.domain.transactie.Transactie;
import be.kdg.se2.shareit.service.ReservatieService;
import io.cucumber.java.en.*;
import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;


@SpringBootTest
@CucumberContextConfiguration
public class AfhalenReservatieSteps {
	ShareItFactory shareIt = new ShareItFactory();

	LocalDate vandaag;
	List<Reservatie> reservaties;
	int aangeeftDatWilOphalenReservatieId;

	@Given("gebruikers")
	public void gebruikers(List<Map<String, String>> dataTable) {
		System.out.println("Gebruikers voor inladen");
		shareIt.getDeelnemerService().getAlleDeelnemers().forEach(System.out::println);
		System.out.println("Gebruikers inladen");
		DataLoader.loadUsers(shareIt.getDeelnemerService());
		System.out.println("Gebruikers na inladen");
		shareIt.getDeelnemerService().getAlleDeelnemers().forEach(System.out::println);
	}

	@Given("gereedschapstypes")
	public void gereedschapstypes(List<Map<String, String>> dataTable) {
		System.out.println("Gereedschapstypes voor inladen");
		shareIt.getGereedschapService().getAlleGereedschapTypes().values().forEach(System.out::println);
		System.out.println("Gereedschapstypes inladen");
		DataLoader.loadGereedschapTypes(shareIt.getGereedschapService());
		System.out.println("Gereedschapstypes na inladen");
		shareIt.getGereedschapService().getAlleGereedschapTypes().values().forEach(System.out::println);
	}

	@Given("gereedschappen")
	public void gereedschappen(List<Map<String, String>> dataTable) {
		System.out.println("Gereedschappen voor inladen");
		shareIt.getGereedschapService().getAlleGereedschappen().values().forEach(System.out::println);
		System.out.println("Gereedschappen inladen");
		DataLoader.loadGereedschappen(shareIt.getGereedschapService(), shareIt.getDeelnemerService());
		System.out.println("Gereedschappen na inladen");
		shareIt.getGereedschapService().getAlleGereedschappen().values().forEach(System.out::println);
	}

	@Given("gereedschapSets")
	public void gereedschapsets(List<Map<String, String>> dataTable) {
		System.out.println("GereedschapSets voor inladen");
		shareIt.getGereedschapService().getAlleGereedschapSets().values().forEach(System.out::println);
		System.out.println("GereedschapSets inladen");
		DataLoader.loadGereedschapSets(shareIt.getReservatieService(), shareIt.getDeelnemerService(), shareIt.getGereedschapService());
		System.out.println("GereedschapSets na inladen");
		shareIt.getGereedschapService().getAlleGereedschapSets().values().forEach(System.out::println);
	}

	@Given("gereedschapSetInhoud")
	public void gereedschapsetinhoud(List<Map<String, String>> dataTable) {
		System.out.println("GereedschapSetInhoud voor inladen");
		System.out.println(shareIt.getGereedschapService().getAlleGereedschapSetsMetInhoud());
		System.out.println("GereedschapSetInhoud inladen");
		DataLoader.fillGereedschapSet(shareIt.getGereedschapService());
		System.out.println("GereedschapSetInhoud na inladen");
		System.out.println(shareIt.getGereedschapService().getAlleGereedschapSetsMetInhoud());
	}

	@Given("reservaties")
	public void reservaties(List<Map<String, String>> dataTable) {
		System.out.println("Reservaties voor inladen");
		shareIt.getReservatieService().getAlleReservaties().values().forEach(System.out::println);
		System.out.println("Reservaties inladen");
		DataLoader.loadReservaties(shareIt.getReservatieService(), shareIt.getDeelnemerService(), shareIt.getGereedschapService());
		System.out.println("Reservaties na inladen");
		shareIt.getReservatieService().getAlleReservaties().values().forEach(System.out::println);
	}

	@Given("today is {string}")
	public void todayIs(String arg0) {
		try {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
			vandaag = LocalDate.parse(arg0, formatter);
			System.out.println("Vandaag is " + vandaag);
		} catch (Exception e) {
			System.out.println("Fout bij het parsen van de datum: " + e.getMessage());
		}
	}


	@When("{string} aangeeft dat {string} zijn reservaties wil ophalen")
	public void aangeeftDatZijnReservatiesWilOphalen(String arg0, String arg1) {
		System.out.println(arg0 + " geeft aan dat " + arg1 + " zijn reservaties wil ophalen");
		reservaties = shareIt.getReservatieController().geefAfhaalbareReservaties(arg0, arg1, vandaag);
		for (Reservatie reservatie : reservaties) {
			System.out.println("Gevonden reservatie: " + reservatie);
		}
	}

	@Then("wordt een lijst met {int} reservaties getoond")
	public void wordtEenLijstMetReservatiesGetoond(int arg0) {
		assertEquals(reservaties.size(), arg0);
	}

	@And("bevat de lijst reservatie {int}")
	public void bevatDeLijstReservatie(int arg0) {
		if (reservaties.stream().filter(reservatie -> reservatie.getReservatieId() == arg0).findFirst().orElse(null) == null) {
			throw new RuntimeException("Reservatie " + arg0 + " niet gevonden");
		} else {
			System.out.println("Reservatie " + arg0 + " gevonden");
		}
	}

	@When("{string} aangeeft dat {string} {string} wil ophalen")
	public void aangeeftDatWilOphalen(String arg0, String arg1, String arg2) {
		reservaties = shareIt.getReservatieController().geefAfhaalbareReservaties(arg0, arg1, vandaag);
		System.out.println(arg0 + " geeft aan dat " + arg1 + " " + arg2 + " wil ophalen");
		int reservatieId = Integer.parseInt(arg2.replaceAll("[^0-9]", ""));
		System.out.println("ReservatieId: " + reservatieId);
		for (Reservatie reservatie : reservaties) {
			if (reservatie.getReservatieId() == reservatieId) {
				System.out.println("Reservatie gevonden: " + reservatie);
				aangeeftDatWilOphalenReservatieId = reservatieId;
			}
		}
	}

	@And("{string} aangeeft dat {string} {string} wil annuleren")
	public void aangeeftDatWilAnnuleren(String arg0, String arg1, String arg2) {
		reservaties = shareIt.getReservatieController().geefAfhaalbareReservaties(arg0, arg1, vandaag);
		System.out.println(arg0 + " geeft aan dat " + arg1 + " " + arg2 + " wil annuleren");
		int reservatieId = Integer.parseInt(arg2.replaceAll("[^0-9]", ""));
		System.out.println("ReservatieId: " + reservatieId);
		for (Reservatie reservatie : reservaties) {
			if (reservatie.getReservatieId() == reservatieId) {
				System.out.println("Reservatie gevonden: " + reservatie);
				aangeeftDatWilOphalenReservatieId = reservatieId;
				Transactie transactie = new Transactie();
				transactie.addReservatieTransacties(reservatie, ReservatieStatus.Type.ANNULATIE_ONTLENER);
				transactie.setTo(shareIt.getDeelnemerService().getDeelnemer(arg1));
				shareIt.getTransactieController().addTrans(transactie);
			}
		}
	}

	@And("{string} bevestigt de afhaling")
	public void bevestigtDeAfhaling(String arg0) {
		System.out.println("alle afhaalbare reservaties:");
		System.out.println(shareIt.getReservatieController().geefAlleAfhaalbareReservaties(vandaag));
		System.out.println(arg0 + " bevestigt afhaling " + aangeeftDatWilOphalenReservatieId);
		shareIt.getReservatieController().registreerAfhaling(aangeeftDatWilOphalenReservatieId);
	}

	@Then("Er wordt een afhalingtransactie aangemaakt")
	public void erWordtEenAfhalingtransactieAangemaakt() {
		System.out.println("alle transacties:");
		shareIt.getTransactieController().getAllTransacties().forEach(System.out::println);
	}

	@And("Er wordt een transactielijn gemaakt voor de ontlening van {string} met een prijs van {int} SP")
	public void erWordtEenTransactielijnGemaaktVoorDeOntleningVanMetEenPrijsVanSP(String arg0, int arg1) {

	}

	@And("Er wordt een transactielijn gemaakt voor de waarborg van {string} met een prijs van {int} SP")
	public void erWordtEenTransactielijnGemaaktVoorDeWaarborgVanMetEenPrijsVanSP(String arg0, int arg1) {
	}

	@And("Er wordt een transactielijn gemaakt voor annulatie van {string} met een prijs van {int} SP")
	public void erWordtEenTransactielijnGemaaktVoorAnnulatieVanMetEenPrijsVanSP(String arg0, int arg1) {
	}

	@And("heeft {string} {int} SP")
	public void heeftSP(String arg0, int arg1) {
	}

	@Then("wordt er geen afhalingtransactie aangemaakt")
	public void wordtErGeenAfhalingtransactieAangemaakt() {

	}

	@And("is de status van de ontlening onveranderd")
	public void isDeStatusVanDeOntleningOnveranderd() {
	}
}
