package be.kdg.se2.shareit.domain.transactie;


import be.kdg.se2.shareit.domain.gebruiker.Gebruiker;
import be.kdg.se2.shareit.domain.reservatie.Reservatie;
import be.kdg.se2.shareit.domain.reservatie.ReservatieStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;


/**
 * Created by jan on 3/12/2016.
 */
public class Transactie {
    private Gebruiker from, to;
    private LocalDateTime tijdstip = LocalDateTime.now();
    private ArrayList<TransactieLijn> lijnen = new ArrayList<TransactieLijn>();

    public Transactie(Gebruiker from, Gebruiker to) {
        this();
        this.from = from;
        this.to = to;
    }

    public Transactie() {
        lijnen = new ArrayList<TransactieLijn>();
    }

    public ArrayList<TransactieLijn> getLijnen() {
        return lijnen;
    }

    public Gebruiker getFrom() {
        return from;
    }

    public void setFrom(Gebruiker from) {
        this.from = from;
    }

    public Gebruiker getTo() {
        return to;
    }

    public void setTo(Gebruiker to) {
        this.to = to;
    }

    public long getSharepoints() {
        long total = 0;
        for (TransactieLijn lijn : lijnen) {
            total += lijn.getSharepoints();
        }
        return total;
    }

    private void addLijn(TransactieLijn lijn) {
        lijnen.add(lijn);
    }

    public void addReservatieTransacties(Reservatie r, ReservatieStatus.Type type) {
        switch (type) {
            case AFGEHAALD:
                this.addLijn(r, ReservatieTransactieLijn.Type.HUUR, r.getPrijs());
                this.addLijn(r, ReservatieTransactieLijn.Type.WAARBORG, r.getWaarborg());
                break;
            case ANNULATIE_AANBIEDER:
                this.addLijn(r, ReservatieTransactieLijn.Type.ANNULATIE, - r.getAnnulatieVergoeding());
                break;
            case ANNULATIE_ONTLENER:
                this.addLijn(r, ReservatieTransactieLijn.Type.ANNULATIE, r.getAnnulatieVergoeding());
                break;
            default:
				//TODO: Log error situation
                break;
        }
    }

    private void addLijn(Reservatie r, ReservatieTransactieLijn.Type transactieLijnType, double bedrag) {
        this.addLijn(new ReservatieTransactieLijn(r, transactieLijnType, bedrag));
    }


}
