package Logika;

import java.util.Collection;

public class PrikazUkol {

    public String proved(Collection<Ukol> ukoly) {
        String vypis = "";

        for (Ukol ukol : ukoly) {
            if (ukol.getStav() == StavUkolu.ZAHAJEN) {
                vypis += ukol.getNazev() + " - probíhá\n";
            } else if (ukol.getStav() == StavUkolu.SPLNEN) {
                vypis += ukol.getNazev() + " - splněno\n";
            }
        }

        if (vypis.isEmpty()) {
            return "Zatím nemáš žádné úkoly.";
        }

        return vypis;
    }
}