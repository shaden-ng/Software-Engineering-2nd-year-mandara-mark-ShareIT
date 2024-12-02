package be.kdg.se2.shareit.controller;

import be.kdg.se2.shareit.configuration.DataLoader;
import be.kdg.se2.shareit.configuration.ShareItFactory;
import be.kdg.se2.shareit.domain.reservatie.Reservatie;
import io.cucumber.java.en.*;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


public class AfhalenReservatieSteps {
	ShareItFactory shareIt = new ShareItFactory();


	@Given("gebruikers")
	public void gebruikers(List<Map<String, String>> dataTable) {
	}

	@Given("gereedschapstypes")
	public void gereedschapstypes(List<Map<String, String>> dataTable) {
	}

	@Given("gereedschappen")
	public void gereedschappen(List<Map<String, String>> dataTable) {
	}

	@Given("gereedschapSets")
	public void gereedschapsets(List<Map<String, String>> dataTable) {
	}

	@Given("gereedschapSetInhoud")
	public void gereedschapsetinhoud(List<Map<String, String>> dataTable) {
	}

	@Given("reservaties")
	public void reservaties(List<Map<String, String>> dataTable) {
	}

	@Given("today is {string}")
	public void todayIs(String arg0) {
		LocalDate date = LocalDate.now();
		System.out.println(date);
	}

	@When("{string} aangeeft dat {string} zijn reservaties wil ophalen")
	public void aangeeftDatZijnReservatiesWilOphalen(String arg0, String arg1) {
		ReservatieController controller = shareIt.getReservatieController();
		controller.geefAfhaalbareReservaties(arg0, arg1, LocalDate.now());
		System.out.println("Reservaties opgehaald");
	}

	@Then("wordt een lijst met {int} reservaties getoond")
	public void wordtEenLijstMetReservatiesGetoond(int arg0) {
		for (Reservatie reservatie : shareIt.getReservatieController().geefAfhaalbareReservaties("Eveline", "Diederik",
				LocalDate.of(2023, 12, 15))) {
			System.out.println(reservatie);
		}
		System.out.println("Lijst met reservaties getoond");
	}

	@And("bevat de lijst reservatie {int}")
	public void bevatDeLijstReservatie(int arg0) {
	}
}
