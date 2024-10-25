package be.kdg.shareIt;

import be.kdg.shareIt.BL.IReservationManager;
import be.kdg.shareIt.BL.ReservationManager;
import be.kdg.shareIt.domain.reservation.Reservation;
import be.kdg.shareIt.domain.user.Member;
import be.kdg.shareIt.domain.util.Address;
import be.kdg.shareIt.domain.util.SharePoint;
import be.kdg.shareIt.ui.ReservationController;

import java.util.List;

public class main {
    public static void main(String[] args) {

        IReservationManager reservationManager = new ReservationManager();
        ReservationController reservationController = new ReservationController(reservationManager);

        List<Reservation> reservationsList = reservationController.giveNowReadyReservations(new Member(1, new SharePoint(100), new Address("AapjeStr", "21", "Hamme", "9220")), new Member(2, new SharePoint(1000000), new Address("IkBenRijkStr", "50", "Antwerpen", "2000")));

        System.out.printf("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-\n");
        System.out.println("Reservations:");
        reservationsList.forEach(System.out::println);
        System.out.printf("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-\n");
    }
}
