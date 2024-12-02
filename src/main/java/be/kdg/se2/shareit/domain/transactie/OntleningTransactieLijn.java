package be.kdg.se2.shareit.domain.transactie;

import be.kdg.se2.shareit.domain.reservatie.Reservatie;
import be.kdg.se2.shareit.domain.reservatie.ReservatieStatus;

public class OntleningTransactieLijn extends TransactieLijn {
    Type transactieLijnType;
    ReservatieStatus.Type reservatiestatusType;
    Reservatie r;

    public void setTransactieLijnType(Type transactieLijnType) {
        this.transactieLijnType = transactieLijnType;
    }

    public Reservatie getReservatie() {
        return r;
    }

    public void setReservatie(Reservatie r) {
        this.r = r;
    }

    public OntleningTransactieLijn(TransactieLijnId id, Reservatie r, Type type, long sharepoints) {
        super(id, sharepoints);
        this.transactieLijnType = type;
        this.r = r;
        this.reservatiestatusType = r.getStatusType();
    }

    public Type getTransactieLijnType() {
        return transactieLijnType;
    }

    public enum Type {
        WAARBORG,
        HUUR,
        ANNULATIE
    }

    @Override
    public String toString() {
        return String.format("%-20s | %-20s | %-20s | %-20s | %-20s\n",
                getId().lijn(), getSharepoints(), transactieLijnType, reservatiestatusType, r.reservatieId);
    }
}




