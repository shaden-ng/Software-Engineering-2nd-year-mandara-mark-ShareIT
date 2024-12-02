package be.kdg.se2.shareit.domain.gereedschap;

import be.kdg.se2.shareit.domain.gebruiker.Deelnemer;
import be.kdg.se2.shareit.domain.gebruiker.Gebruiker;

/**
 * Created by jan on 3/12/2016.
 */
public class EnkelGereedschap extends Gereedschap {

    private int dagPrijs;
    private int waarde;
    private int aankoopprijs;

    public EnkelGereedschap(long id, Deelnemer aanbieder, GereedschapType type, int dagPrijs, String beschrijving, int waarde, int aankoopprijs) {
        super(id, aanbieder, type, beschrijving);
        this.waarde = waarde;
        this.setAankoopprijs(aankoopprijs);
        this.setWaarde(waarde);
        this.setDagPrijs(dagPrijs);
    }

    public EnkelGereedschap(long id, Deelnemer aanbieder, GereedschapType type, String beschrijving, int dagPrijs) {
        super(id, aanbieder, type, beschrijving);
        this.setDagPrijs(dagPrijs);
    }

    public EnkelGereedschap(Deelnemer aanbieder, GereedschapType type, String beschrijving, int dagPrijs) {
        super(aanbieder, type, beschrijving);
        this.setDagPrijs(dagPrijs);
    }


    public EnkelGereedschap(Deelnemer aanbieder) {

        super(aanbieder);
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
    public int getDagPrijs() {
        return this.dagPrijs;
    }


    public void setDagPrijs(int dagPrijs) {
        this.dagPrijs = dagPrijs;
    }


}
