package be.kdg.shareIt.BL;

import be.kdg.shareIt.domain.reservation.Reservation;
import be.kdg.shareIt.domain.user.Member;
import be.kdg.shareIt.domain.user.User;

import java.util.List;

public interface IReservationManager {
    List<Reservation> giveNowReadyReservations(User provider, User borrower);
}
