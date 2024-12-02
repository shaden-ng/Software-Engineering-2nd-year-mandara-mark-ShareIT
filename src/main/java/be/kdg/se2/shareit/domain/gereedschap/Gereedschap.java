package be.kdg.se2.shareit.domain.gereedschap;

import be.kdg.se2.shareit.domain.gebruiker.Deelnemer;

public abstract class Gereedschap {
    protected GereedschapType type;
    protected long id;
    protected Deelnemer aanbieder;
    protected String beschrijving;
    private GereedschapStatus status;


    public long getId() {
        return id;
    }

    public Gereedschap(long id, Deelnemer aanbieder, GereedschapType type, String beschrijving) {
        this.id = id;
        this.aanbieder = aanbieder;
        this.type = type;
        this.beschrijving = beschrijving;
        this.status = new Actief();
    }

    public Deelnemer getAanbieder() {
        return aanbieder;
    }

    public void setAanbieder(Deelnemer aanbieder) {
        this.aanbieder = aanbieder;
    }

    public Gereedschap(Deelnemer aanbieder) {
        this.aanbieder = aanbieder;
    }

    public Gereedschap(Deelnemer aanbieder, GereedschapType type,String bechrijving) {
        this.aanbieder = aanbieder;
        this.type = type;
        this.beschrijving = bechrijving;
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

    @Override
    public String toString() {
        return "Gereedschap{" +
          "type=" + type +
          ", id=" + id +
          ", aanbieder=" + aanbieder +
          ", beschrijving='" + beschrijving + "\'}\n";
    }
}
