package be.kdg.shareIt.domain.reservation;

import be.kdg.shareIt.domain.user.User;
import be.kdg.shareIt.domain.util.SharePoint;
import be.kdg.shareIt.domain.util.TypeTransation;

import java.time.LocalDateTime;
import java.util.Objects;


public class Transaction {

    private TypeTransation typeTransation;
    private SharePoint amount;
    private LocalDateTime time;

    private User borrower;
    private User provider;

    public Transaction(TypeTransation typeTransation, SharePoint amount, LocalDateTime time) {
        this.typeTransation = typeTransation;
        this.amount = amount;
        this.time = time;
    }

    public Transaction(TypeTransation typeTransation, SharePoint amount, LocalDateTime time, User borrower, User provider) {
        this.typeTransation = typeTransation;
        this.amount = amount;
        this.time = time;
        this.borrower = borrower;
        this.provider = provider;
    }

    public TypeTransation getTypeTransation() {
        return typeTransation;
    }

    public void setTypeTransation(TypeTransation typeTransation) {
        this.typeTransation = typeTransation;
    }

    public SharePoint getAmount() {
        return amount;
    }

    public void setAmount(SharePoint amount) {
        this.amount = amount;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public User getBorrower() {
        return borrower;
    }

    public void setBorrower(User borrower) {
        this.borrower = borrower;
    }

    public User getProvider() {
        return provider;
    }

    public void setProvider(User provider) {
        this.provider = provider;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Transaction that = (Transaction) o;
        return Objects.equals(time, that.time) && Objects.equals(borrower, that.borrower) && Objects.equals(provider, that.provider);
    }

    @Override
    public int hashCode() {
        return Objects.hash(time, borrower, provider);
    }
}
