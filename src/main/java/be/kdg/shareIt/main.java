package be.kdg.shareIt;

import be.kdg.shareIt.BL.IReservationManager;
import be.kdg.shareIt.BL.ReservationManager;
import be.kdg.shareIt.domain.reservation.Reservation;
import be.kdg.shareIt.domain.user.Member;
import be.kdg.shareIt.domain.user.User;
import be.kdg.shareIt.domain.util.Address;
import be.kdg.shareIt.domain.util.SharePoint;
import be.kdg.shareIt.ui.ReservationController;

import java.util.List;

public class main {
    public static void main(String[] args) {

        IReservationManager reservationManager = new ReservationManager();
        ReservationController reservationController = new ReservationController(reservationManager);

        List<Reservation> reservationsList = reservationController.giveNowReadyReservations(new User(1, "Eveline", "eveline.persoon@echtpersoon.be"), new User(2, "Diederik", "diederik.nieuwpersoon@echtpersoon.be"));

        System.out.print("\n-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-\n");
        System.out.println("Reservations:");
        reservationsList.forEach(System.out::println);
        System.out.print("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-\n");
    }
}
