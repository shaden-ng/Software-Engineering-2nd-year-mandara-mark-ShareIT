package be.kdg.se2.shareit.controller;

/**
 * Alexander Van Puyenbroeck
 * 2/12/2024
 * 18
 * 46
 */
public class MyStepdefs {
    public MyStepdefs() {
        When("^\"([^\"]*)\" aangeeft dat \"([^\"]*)\" \"([^\"]*)\" wil ophalen$", (String arg0, String arg1, String arg2) -> {
        });
        And("^\"([^\"]*)\" aangeeft dat \"([^\"]*)\" \"([^\"]*)\" wil annuleren$", (String arg0, String arg1, String arg2) -> {
        });
        And("^\"([^\"]*)\" bevestigt de afhaling$", (String arg0) -> {
        });
        Then("^Er wordt een afhalingtransactie aangemaakt$", () -> {
        });
        And("^Er wordt een transactielijn gemaakt voor de ontlening van \"([^\"]*)\" met een prijs van (\\d+) SP$", (String arg0, Integer arg1) -> {
        });
        And("^Er wordt een transactielijn gemaakt voor de waarborg van \"([^\"]*)\" met een prijs van (\\d+) SP$", (String arg0, Integer arg1) -> {
        });
        And("^Er wordt een transactielijn gemaakt voor annulatie van \"([^\"]*)\" met een prijs van -(\\d+) SP$", (String arg0, Integer arg1) -> {
        });
        And("^heeft \"([^\"]*)\" (\\d+) SP$", (String arg0, Integer arg1) -> {
        });
    }
}