package be.kdg.se2.shareit.domain.gereedschap;

import be.kdg.se2.shareit.domain.gebruiker.Deelnemer;

import java.time.LocalDate;

public abstract class Gereedschap {
    protected GereedschapType type;
    protected int id;
    protected Deelnemer aanbieder;
    protected String beschrijving;
    private GereedschapStatus status;
    protected LocalDate beginDatum;
    protected LocalDate eindDatum;

    public int getId() {
        return id;
    }

    public Gereedschap(int id, Deelnemer aanbieder, GereedschapType type, String beschrijving) {
        this.id = id;
        this.aanbieder = aanbieder;
        this.type = type;
        this.beschrijving = beschrijving;
        this.status = new Actief(); // default status
        this.beginDatum = LocalDate.now(); // default datum
        this.eindDatum = LocalDate.now(); // default datum
    }

    public Deelnemer getAanbieder() {
        return aanbieder;
    }

    public void setAanbieder(Deelnemer aanbieder) {
        this.aanbieder = aanbieder;
    }

    public GereedschapType getType() {
        return type;
    }

    public void setType(GereedschapType type) {
        this.type = type;
    }

    public abstract int getDagPrijs();

    public long getWaarborg() {
        return type.getWaarborg();
    }

    public LocalDate getBeginDatum() {
        return beginDatum;
    }

    public void setBeginDatum(LocalDate beginDatum) {
        this.beginDatum = beginDatum;
    }

    public LocalDate getEindDatum() {
        return eindDatum;
    }

    public void setEindDatum(LocalDate eindDatum) {
        this.eindDatum = eindDatum;
    }

    public GereedschapStatus getStatus() {
        return status;
    }

    public void setStatus(GereedschapStatus status) {
        this.status = status;
    }

    public void notifyExperts() {
        // Implementatie om experts te verwittigen bij TeKeuren status
        System.out.println("Experts zijn verwittigd over gereedschap dat opnieuw gekeurd moet worden.");
    }

    @Override
    public String toString() {
        return "Gereedschap{" +
                "type=" + type +
                ", id=" + id +
                ", aanbieder=" + aanbieder +
                ", beschrijving='" + beschrijving + '\'' +
                ", beginDatum=" + beginDatum +
                ", eindDatum=" + eindDatum +
                ", status=" + status.getStatusNaam() +
                '}';
    }
}
