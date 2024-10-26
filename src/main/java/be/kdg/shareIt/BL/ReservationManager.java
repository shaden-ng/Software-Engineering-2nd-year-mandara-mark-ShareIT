package be.kdg.shareIt.BL;

import be.kdg.shareIt.domain.reservation.Reservation;
import be.kdg.shareIt.domain.reservation.Transaction;
import be.kdg.shareIt.domain.user.Member;
import be.kdg.shareIt.domain.user.User;
import be.kdg.shareIt.domain.util.Address;
import be.kdg.shareIt.domain.util.ReservationStatus;
import be.kdg.shareIt.domain.util.SharePoint;
import be.kdg.shareIt.domain.util.TypeTransation;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ReservationManager implements IReservationManager {

    private List<Reservation> reservations = new ArrayList<>();
    private List<Transaction> transactions = new ArrayList<>();
    private List<User> users = new ArrayList<>();
    private List<Member> members = new ArrayList<>();

    private void fillReservations() {
        this.reservations.add(new Reservation(LocalDate.of(2024, 12, 15), LocalDate.of(2024, 12, 17), ReservationStatus.RETURNED, new SharePoint(1), new SharePoint(10)));
        this.reservations.add(new Reservation(LocalDate.of(2024, 12, 15), LocalDate.of(2024, 12, 18), ReservationStatus.RETURNED, new SharePoint(1), new SharePoint(10)));
        this.reservations.add(new Reservation(LocalDate.of(2024, 12, 17), LocalDate.of(2024, 12, 18), ReservationStatus.RETURNED, new SharePoint(1.5), new SharePoint(15)));
        this.reservations.add(new Reservation(LocalDate.of(2024, 12, 30), LocalDate.of(2024, 12, 31), ReservationStatus.READY, new SharePoint(20), new SharePoint(200)));
    }

    private void fillUsers() {
        this.users.add(new User(1, "Eveline", "eveline.persoon@echtpersoon.be"));
        this.users.add(new User(2, "Diederik", "diederik.nieuwpersoon@echtpersoon.be"));
    }

    private void fillMembers() {
        this.members.add(new Member(1, new SharePoint(100), new Address("AapjeStr", "21", "Hamme", "9220")));
        this.members.add(new Member(2, new SharePoint(1000000), new Address("IkBenRijkStr", "50", "Antwerpen", "2000")));
    }

    private void fillTransaction() {
        this.transactions.add(new Transaction(TypeTransation.PURCHASE, new SharePoint(10), LocalDateTime.of(2024, 12, 30, 10, 25, 30), users.get(1), users.get(0)));
    }


    @Override
    public List<Reservation> giveNowReadyReservations(User provider, User borrower) {
        fillReservations();
        fillMembers();
        fillUsers();
        fillTransaction();

        users.get(0).setRoles(List.of(members.get(0)));
        users.get(1).setRoles(List.of(members.get(1)));

        members.get(0).setUser(users.get(0));
        members.get(1).setUser(users.get(1));



        // Old way
        //List<Reservation> readyReservations = new ArrayList<>();
        /*for (Reservation reservation : reservations) {
            if (reservation.getPickupDateTime().isEqual(LocalDate.of(2024, 12, 30))) {
                for (Transaction transaction : transactions) {
                    if (transaction.getProvider().equals(provider) && transaction.getBorrower().equals(borrower)) {
                        readyReservations.add(reservation);
                    }
                }
            }
        }*/

        return reservations.stream()
                .filter(reservation -> reservation.getPickupDateTime().isEqual(LocalDate.of(2024, 12, 30)))
                .flatMap(reservation -> transactions.stream()
                        .filter(transaction -> transaction.getProvider().equals(provider) && transaction.getBorrower().equals(borrower))
                        .map(transaction -> reservation))
                .collect(Collectors.toList());
        //return readyReservations;
    }
}
