package be.kdg.se2.shareit.domain.gereedschap;

import be.kdg.se2.shareit.domain.gebruiker.Gebruiker;

public abstract class Gereedschap {
    protected GereedschapType type;
    protected long id;
    protected Gebruiker aanbieder;
    protected String beschrijving;
    private GereedschapStatus status;


    public long getId() {
        return id;
    }

    public Gereedschap(long id, Gebruiker aanbieder, GereedschapType type, String beschrijving) {
        this.id = id;
        this.aanbieder = aanbieder;
        this.type = type;
        this.beschrijving = beschrijving;
        this.status = new Actief();
    }

    public Gebruiker getAanbieder() {
        return aanbieder;
    }

    public void setAanbieder(Gebruiker aanbieder) {
        this.aanbieder = aanbieder;
    }

    public Gereedschap(Gebruiker aanbieder) {
        this.aanbieder = aanbieder;
    }

    public Gereedschap(Gebruiker aanbieder, GereedschapType type,String bechrijving) {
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
