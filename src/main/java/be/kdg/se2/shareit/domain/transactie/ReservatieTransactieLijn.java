package be.kdg.se2.shareit.domain.transactie;

import be.kdg.se2.shareit.domain.reservatie.Reservatie;
import be.kdg.se2.shareit.domain.reservatie.ReservatieStatus;

public class ReservatieTransactieLijn  extends TransactieLijn {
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



    public ReservatieTransactieLijn(Reservatie r, Type type, double sharepoints) {
        super(sharepoints);
        this.transactieLijnType =type;
        this.r = r;
        this.reservatiestatusType= r.getStatusType();
    }

    public Type getTransactieLijnType() {
        return transactieLijnType;
    }

    public enum Type {
        WAARBORG,
        HUUR,
        ANNULATIE}
}




