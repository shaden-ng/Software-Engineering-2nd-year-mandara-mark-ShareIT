package be.kdg.se2;

import be.kdg.se2.shareit.configuration.DataLoader;
import be.kdg.se2.shareit.configuration.ShareItFactory;
import be.kdg.se2.shareit.domain.gebruiker.Deelnemer;
import be.kdg.se2.shareit.domain.gereedschap.GereedschapSet;
import be.kdg.se2.shareit.domain.reservatie.Reservatie;
import be.kdg.se2.shareit.domain.reservatie.ReservatieStatus;
import be.kdg.se2.shareit.domain.transactie.Transactie;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


import javax.xml.crypto.dsig.TransformService;
import java.time.LocalDate;

@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        ShareItFactory shareIt = new ShareItFactory();
        DataLoader dataLoader = new DataLoader();

        dataLoader.loadData(shareIt.getDeelnemerService(), shareIt.getGereedschapService(), shareIt.getReservatieService());
        // Reservaties VOOR afhaling
        System.out.println("Afhaalbare reservaties VOOR afhaling:");
        System.out.printf("%-20s | %-20s | %-20s | %-20s | %-20s | %-20s%n", "id", "ontlener", "gereedschap", "begin", "einde", "status");
        for (Reservatie reservatie : shareIt.getReservatieController().geefAfhaalbareReservaties("Eveline", "Diederik",
                LocalDate.of(2024, 12, 15))) {
            System.out.println(reservatie);
        }

        // Sharepoints VOOR afhaling
        System.out.println("\nDeelnemers en hun sharepoints VOOR afhaling:");
        System.out.printf("%-20s | %-20s | %-20s%n", "id", "login", "sharepoints");
        for (Deelnemer deelnemer : shareIt.getReservatieController().getDeelnemersOfReservatie(1)) {
            System.out.println(deelnemer);
        }

        // Afhaling
        shareIt.getReservatieController().registreerAfhaling(1);
        System.out.println("\nReservatie 1 geregistreerd als afgehaald...\n");

        // Reservaties NA afhaling
        System.out.println("Afhaalbare reservaties NA afhaling:");
        System.out.printf("%-20s | %-20s | %-20s | %-20s | %-20s | %-20s%n", "id", "ontlener", "gereedschap", "begin", "einde", "status");
        for (Reservatie reservatie : shareIt.getReservatieController().geefAfhaalbareReservaties("Eveline", "Diederik",
                LocalDate.of(2024, 12, 15))) {
            System.out.println(reservatie);
        }

        // Sharepoints NA afhaling
        System.out.println("\nDeelnemers en hun sharepoints NA afhaling:");
        System.out.printf("%-20s | %-20s | %-20s%n", "id", "login", "sharepoints");
        for (Deelnemer deelnemer : shareIt.getReservatieController().getDeelnemersOfReservatie(1)) {
            System.out.println(deelnemer);
        }

        // Transacties
        System.out.println("\nAlle transacties die zijn gebeurd:");
        for (Transactie transactie : shareIt.getTransactieController().getAllTransacties()) {
            System.out.println(transactie);
        }
    }
}