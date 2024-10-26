package be.kdg.shareIt.domain.user;

import be.kdg.shareIt.domain.reservation.Transaction;
import be.kdg.shareIt.domain.util.Address;
import be.kdg.shareIt.domain.util.Geolocation;
import be.kdg.shareIt.domain.util.SharePoint;

import java.util.List;
import java.util.Objects;


public class Member extends Role {

    private int userId;
    private SharePoint sharePoint;
    private Address address;
    private Geolocation geolocation;

    private List<Transaction> transactions = null;

    public Member() {
    }

    public Member(int userId, SharePoint sharePoint, Address address) {
        this.userId = userId;
        this.sharePoint = sharePoint;
        this.address = address;
    }

    public Member(int userId, SharePoint sharePoint, Address address, Geolocation geolocation) {
        this.userId = userId;
        this.sharePoint = sharePoint;
        this.address = address;
        this.geolocation = geolocation;
    }

    public void setUser(User user) {
        super.setUser(user);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Member member = (Member) o;
        return userId == member.userId ;
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId);
    }
}
