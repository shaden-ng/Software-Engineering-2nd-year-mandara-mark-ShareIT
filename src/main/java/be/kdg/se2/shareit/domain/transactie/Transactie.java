package be.kdg.se2.shareit.domain.transactie;


import be.kdg.se2.shareit.domain.gebruiker.Gebruiker;
import be.kdg.se2.shareit.domain.reservatie.Reservatie;
import be.kdg.se2.shareit.domain.reservatie.ReservatieStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;


/**
 * Created by jan on 3/12/2016.
 */
public class Transactie {
    private Gebruiker from, to;
    private LocalDateTime tijdstip = LocalDateTime.now();
    private ArrayList<TransactieLijn> lijnen = new ArrayList<TransactieLijn>();
    private Logger logger = Logger.getLogger(this.getClass().getName());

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
                this.addLijn(r, OntleningTransactieLijn.Type.HUUR, r.getPrijs());
                this.addLijn(r, OntleningTransactieLijn.Type.WAARBORG, r.getWaarborg());
                break;
            case ANNULATIE_AANBIEDER:
                this.addLijn(r, OntleningTransactieLijn.Type.ANNULATIE, - r.getAnnulatieVergoeding());
                break;
            case ANNULATIE_ONTLENER:
                this.addLijn(r, OntleningTransactieLijn.Type.ANNULATIE, r.getAnnulatieVergoeding());
                break;
            default:
                logger.log(Level.SEVERE,"Onbekend reservatie status type: {}", type);
                throw new IllegalArgumentException("Onbekend reservatie status type: \" + type");
        }
    }

    private void addLijn(Reservatie r, OntleningTransactieLijn.Type transactieLijnType, double bedrag) {
        this.addLijn(new OntleningTransactieLijn(r, transactieLijnType, bedrag));
    }


}
