package be.kdg.shareIt.domain.reservation;

import be.kdg.shareIt.domain.transaction.Pickup;
import be.kdg.shareIt.domain.transaction.Return;
import be.kdg.shareIt.domain.transaction.Transaction;
import be.kdg.shareIt.domain.user.Member;
import be.kdg.shareIt.domain.util.ReservationStatus;
import be.kdg.shareIt.domain.util.SharePoint;

import java.time.LocalDate;
import java.util.List;

public class Reservation {

    private LocalDate pickupDateTime;
    private LocalDate returnDateTime;
    private ReservationStatus status;
    private SharePoint cancellationFee;
    private SharePoint rentPrice;

    private List<Item> items;
    private Return returnItem;
    private Pickup pickupItem;
    private List<Transaction> transactions;

    public Reservation(LocalDate pickupDateTime, LocalDate returnDateTime, ReservationStatus status, SharePoint cancellationFee, SharePoint rentPrice) {
        this.pickupDateTime = pickupDateTime;
        this.returnDateTime = returnDateTime;
        this.status = status;
        this.cancellationFee = cancellationFee;
        this.rentPrice = rentPrice;
    }


    public LocalDate getPickupDateTime() {
        return pickupDateTime;
    }

    public void setPickupDateTime(LocalDate pickupDateTime) {
        this.pickupDateTime = pickupDateTime;
    }

    public LocalDate getReturnDateTime() {
        return returnDateTime;
    }

    public void setReturnDateTime(LocalDate returnDateTime) {
        this.returnDateTime = returnDateTime;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    public SharePoint getCancellationFee() {
        return cancellationFee;
    }

    public void setCancellationFee(SharePoint cancellationFee) {
        this.cancellationFee = cancellationFee;
    }

    public SharePoint getRentPrice() {
        return rentPrice;
    }

    public void setRentPrice(SharePoint rentPrice) {
        this.rentPrice = rentPrice;
    }

    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }

    public Return getReturnItem() {
        return returnItem;
    }

    public void setReturnItem(Return returnItem) {
        this.returnItem = returnItem;
    }

    public Pickup getPickupItem() {
        return pickupItem;
    }

    public void setPickupItem(Pickup pickupItem) {
        this.pickupItem = pickupItem;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "pickupDateTime=" + pickupDateTime +
                ", returnDateTime=" + returnDateTime +
                ", status=" + status +
                ", cancellationFee=" + cancellationFee +
                ", rentPrice=" + rentPrice +
                ", items=" + items +
                ", returnItem=" + returnItem +
                ", pickupItem=" + pickupItem +
                ", transactions=" + transactions +
                '}';
    }
}
