package be.kdg.se2.shareit.controller;

import be.kdg.se2.shareit.configuration.DataLoader;
import be.kdg.se2.shareit.configuration.ShareItFactory;
import be.kdg.se2.shareit.domain.gebruiker.Deelnemer;
import be.kdg.se2.shareit.domain.reservatie.Reservatie;
import be.kdg.se2.shareit.domain.transactie.Transactie;
import be.kdg.se2.shareit.service.ReservatieService;
import be.kdg.se2.shareit.service.TransactieService;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.time.LocalDate;
import java.util.List;

public class ontleningAnnulatieSteps {
    ShareItFactory shareIt = new ShareItFactory();
    ReservatieController reservatieController = shareIt.getReservatieController();
    TransactieController transactieController = shareIt.getTransactieController();
    private List<Reservatie> reservaties;


    public void ontleningAnnulatieSteps() {
        // Controllers kunnen worden geïnjecteerd via een Dependency Injection-framework,
        // of handmatig worden geconfigureerd als hieronder:
        DataLoader.loadReservations(shareIt.getReservatieService());
    }

    @Given("het is vandaag {string}")
    public void todayIs(String arg0) {
        LocalDate vandaag = LocalDate.parse(arg0);
    }

    @When("{string} aangeeft dat {string} {string} wil ophalen")
    public void aangeeftDatWilOphalen(String arg0, String arg1, String arg2) {
        reservaties = reservatieController.geefAfhaalbareReservaties(arg0, arg1, LocalDate.now());
        for (Reservatie reservatie : reservaties) {
            if (reservatie.getReservatieId() == Long.parseLong(arg2)) {
                reservatieController.registreerAfhaling(reservatie.getReservatieId());
            }
        }
    }
    
    @And("{string} aangeeft dat {string} {string} wil annuleren")
    public void aangeeftDatWilAnnuleren(String arg0, String arg1, String arg2) {
        String ontlener = arg1;
        String aanbieder = arg0;
        String reservatieIdStr = arg2.replaceAll("[^0-9]", "");
        Reservatie res = reservatieController.getReservatie(Long.parseLong(reservatieIdStr));
        if (res == null) {
            // Handle the case where the reservation is not found
            System.out.println("Reservatie met ID " + reservatieIdStr + " is niet gevonden.");
            return;  // Exit the method to avoid NullPointerException
        }
        reservatieController.getDeelnemersOfReservatie(Long.parseLong(reservatieIdStr));

        if (res.getOntlener().equals(ontlener)) {
            reservatieController.registreerAnnulatie(Long.parseLong(arg2), false);
        } else if (res.getAanbieder().equals(aanbieder)) {
            reservatieController.registreerAnnulatie(Long.parseLong(arg2), true);
        }
    }

    @And("{string} bevestigt de afhaling")
    public void bevestigtDeAfhaling(String arg0) {

    }

    @Then("Er wordt een afhalingtransactie aangemaakt")
    public void erWordtEenAfhalingtransactieAangemaakt() {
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
}