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
        int oddelovac = vstup.indexOf(" na ");
        Inventar inventar = herniPlan.getInventar();
        Lokace lokace = herniPlan.getAktualniLokace();
        if (oddelovac >= 0) {
            return inventar.pouzij(vstup.substring(0, oddelovac),
                    vstup.substring(oddelovac + 4), lokace);
        }

        for (int mezera = vstup.lastIndexOf(' '); mezera > 0;
             mezera = vstup.lastIndexOf(' ', mezera - 1)) {
            String predmet = vstup.substring(0, mezera);
            if (inventar.maPredmet(predmet)) {
                return inventar.pouzij(predmet, vstup.substring(mezera + 1), lokace);
            }
        }
        return "Tento předmět nemáš.";
    }

    @Override
    public String getNazev() {
        return "pouzij";
    }
}
