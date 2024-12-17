package be.kdg.se2.shareit.domain.gereedschap;

import be.kdg.se2.shareit.domain.gebruiker.Deelnemer;
import be.kdg.se2.shareit.domain.gebruiker.Gebruiker;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class GereedschapSet extends Gereedschap {
    private List<Gereedschap> gereedschappen = new ArrayList<>();

    public GereedschapSet(int id, Deelnemer aanbieder, GereedschapType type, String beschrijving) {
        super(id, aanbieder, type, beschrijving);
    }

    public GereedschapSet(Deelnemer aanbieder, GereedschapType type, String beschrijving) {
        super(0, aanbieder, type, beschrijving);  // Stel 'id' in op 0 of een andere standaardwaarde
    }

    @Override
    public long getDagPrijs() {
        long totaalGereedschappPris = 0;
        for (Gereedschap gereedschap : gereedschappen) {
            totaalGereedschappPris += gereedschap.getDagPrijs();
        }
        return totaalGereedschappPris;
    }

    @Override
    public long getWaarborg() {
        long totaalWaarborg = 0;
        for (Gereedschap gereedschap : gereedschappen) {
            totaalWaarborg += gereedschap.getWaarborg();
        }
        return totaalWaarborg;
    }

    public void add(Gereedschap g){
        gereedschappen.add(g);
    }

    public void remove(Gereedschap g){
        gereedschappen.remove(g);

    }

    public List<Gereedschap> getGereedschappen() {
        return gereedschappen;
    }

    public char[] getBeschrijving() {
        return beschrijving.toCharArray();
    }
}
