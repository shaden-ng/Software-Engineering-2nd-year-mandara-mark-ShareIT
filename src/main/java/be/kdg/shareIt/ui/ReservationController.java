package be.kdg.shareIt.ui;


import be.kdg.shareIt.BL.IReservationManager;
import be.kdg.shareIt.domain.reservation.Reservation;
import be.kdg.shareIt.domain.user.Member;
import be.kdg.shareIt.domain.user.User;

import java.util.List;

public class ReservationController {

    private IReservationManager reservationManager;

    public ReservationController(IReservationManager reservationManager) {
        this.reservationManager = reservationManager;
    }

    public List<Reservation> giveNowReadyReservations(User provider, User borrower) {
        return reservationManager.giveNowReadyReservations(provider, borrower);
    }
}
