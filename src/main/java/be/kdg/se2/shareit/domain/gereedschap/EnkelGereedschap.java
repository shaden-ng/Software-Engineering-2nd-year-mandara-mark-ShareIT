package be.kdg.se2.shareit.domain.gereedschap;

import be.kdg.se2.shareit.domain.gebruiker.Deelnemer;

/**
 * Created by jan on 3/12/2016.
 */
public class EnkelGereedschap extends Gereedschap {

    private long dagPrijs;
    private int waarde;
    private int aankoopprijs;

    public EnkelGereedschap(int id, Deelnemer aanbieder, GereedschapType type, int dagPrijs, String beschrijving, int waarde, int aankoopprijs) {
        super(id, aanbieder, type, beschrijving);
        this.waarde = waarde;
        this.setAankoopprijs(aankoopprijs);
        this.setWaarde(waarde);
        this.setDagPrijs(dagPrijs);
    }

    public EnkelGereedschap(int id, Deelnemer aanbieder, GereedschapType type, String beschrijving, int dagPrijs) {
        super(id, aanbieder, type, beschrijving);
        this.setDagPrijs(dagPrijs);
    }

    public EnkelGereedschap(Deelnemer aanbieder, GereedschapType type, String beschrijving, int dagPrijs) {
        super(0, aanbieder, type, beschrijving);  // Stel id in op 0 (of een andere logische standaardwaarde)
        this.setDagPrijs(dagPrijs);
    }


    public EnkelGereedschap(Deelnemer aanbieder) {
        super(0, aanbieder, new GereedschapType(), "");  // Voeg een standaard id toe, of zorg voor een logica om het te genereren
    }

    public int getWaarde() {
        return waarde;
    }

    public void setWaarde(int waarde) {
        this.waarde = waarde;
    }

    public int getAankoopprijs() {
        return aankoopprijs;
    }

    public void setAankoopprijs(int aankoopprijs) {
        this.aankoopprijs = aankoopprijs;
    }

    @Override
    public long getDagPrijs() {
        return dagPrijs;
    }

    @Override
    public long getWaarborg() {
        return type.getWaarborg();
    }

    public void setDagPrijs(int dagPrijs) {
        this.dagPrijs = dagPrijs;
    }


}
