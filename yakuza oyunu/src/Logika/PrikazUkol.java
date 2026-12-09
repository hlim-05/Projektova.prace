package Logika;

import java.util.Collection;

public class PrikazUkol implements IPrikaz {

    private final HerniPlan herniPlan;

    public PrikazUkol(HerniPlan herniPlan) {
        this.herniPlan = herniPlan;
    }

    public PrikazUkol() {
        this(null);
    }

    @Override
    public String provedPrikaz(String... parametry) {
        return proved(herniPlan.getUkoly());
    }

    @Override
    public String getNazev() {
        return "ukol";
    }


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