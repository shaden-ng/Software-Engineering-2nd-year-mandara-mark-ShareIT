package be.kdg.se2.shareit.controller;

import io.cucumber.java.en.*;

import java.util.List;
import java.util.Map;

public class AfhalenReservatieSteps {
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
	}

	@When("{string} aangeeft dat {string} zijn reservaties wil ophalen")
	public void aangeeftDatZijnReservatiesWilOphalen(String arg0, String arg1) {
	}

	@Then("wordt een lijst met {int} reservaties getoond")
	public void wordtEenLijstMetReservatiesGetoond(int arg0) {
	}

	@And("bevat de lijst reservatie {int}")
	public void bevatDeLijstReservatie(int arg0) {
	}
}
