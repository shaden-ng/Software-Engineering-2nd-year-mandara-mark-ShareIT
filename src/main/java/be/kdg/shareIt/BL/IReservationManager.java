package be.kdg.shareIt.BL;

import be.kdg.shareIt.domain.reservation.Reservation;
import be.kdg.shareIt.domain.user.Member;

import java.util.List;

public interface IReservationManager {
    List<Reservation> giveNowReadyReservations(Member provider, Member borrower);
}
