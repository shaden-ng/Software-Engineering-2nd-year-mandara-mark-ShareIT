package be.kdg.shareIt.domain.util;

public class SharePoint {

    private double amount;


    public SharePoint(double amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "SharePoint{" +
                "amount=" + amount +
                '}';
    }
}
