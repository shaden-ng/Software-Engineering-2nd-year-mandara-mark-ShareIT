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

        System.out.println("Afhaalbare reservaties:");
        for (Reservatie reservatie : shareIt.getReservatieController().geefAfhaalbareReservaties("Eveline", "Diederik",
                LocalDate.of(2024, 12, 15))) {
            System.out.println(reservatie);
        }

        System.out.println("\nReservatie 1 geregistreerd als afgehaald...\n");
        shareIt.getReservatieController().registreerAfhaling(1);

        System.out.println("Afhaalbare reservaties:");
        for (Reservatie reservatie : shareIt.getReservatieController().geefAfhaalbareReservaties("Eveline", "Diederik",
                LocalDate.of(2024, 12, 15))) {
            System.out.println(reservatie);
        }

        System.out.println("\nAlle Transacties:");
        for (Transactie transactie : shareIt.getTransactieController().getAllTransacties()) {
            System.out.println(transactie);
        }
    }
}