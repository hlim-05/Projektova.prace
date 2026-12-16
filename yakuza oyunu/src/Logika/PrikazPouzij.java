package Logika;

public class PrikazPouzij implements IPrikaz {
    private final HerniPlan herniPlan;

    public PrikazPouzij(HerniPlan herniPlan) {
        this.herniPlan = herniPlan;
    }

    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length < 2) {
            return "Co chceš použít a na co?";
        }

        String vstup = String.join(" ", parametry);
        Inventar inventar = herniPlan.getInventar();
        Lokace lokace = herniPlan.getAktualniLokace();

        for (int i = vstup.length() - 1; i >= 0; i--) {
            if (vstup.charAt(i) == ' ') {
                String predmet = vstup.substring(0, i);
                if (inventar.maPredmet(predmet)) {
                    String cil = vstup.substring(i + 1);
                    return inventar.pouzij(predmet, cil, lokace);
                }
            }
        }

        return "Tento předmět nemáš.";
    }

    @Override
    public String getNazev() {
        return "pouzij";
    }
}
