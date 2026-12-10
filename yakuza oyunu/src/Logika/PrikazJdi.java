package Logika;

public class PrikazJdi implements IPrikaz {
    private final HerniPlan herniPlan;

    public PrikazJdi(HerniPlan herniPlan) { this.herniPlan = herniPlan; }

    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "Kam chceš jít?";
        }
        Smer smer = Smer.zTextu(parametry[0]);
        Vychod vychod = (smer == null) ? null : herniPlan.getAktualniLokace().getVychod(smer);
        if (vychod == null) {
            return "Tímto směrem jít nemůžeš.";
        }

        StavVychodu stav = vychod.getStav();
        if (stav == StavVychodu.ZAMCENY) {
            if (!herniPlan.getInventar().maPredmet("klic")) {
                return "Dveře jsou zamčené.";
            }
            herniPlan.getInventar().odeberPredmet(herniPlan.getInventar().najdiPredmet("klic"));
            vychod.setStav(StavVychodu.VOLNY);
            Vychod opacnyVychod = vychod.getCil().getVychod(Smer.ZAPAD);
            opacnyVychod.setStav(StavVychodu.VOLNY);
        }
        if (stav == StavVychodu.HESLO
                && (parametry.length != 2 || !parametry[1].equals(vychod.getPodminka()))) {
            return "Dveře jsou zavřené. Odemkne je jen správné heslo.";
        }
        if (stav == StavVychodu.TMA && !herniPlan.getInventar().maPredmet(vychod.getPodminka())) {
            return "Je tam tma, schody nevidíš.";
        }

        herniPlan.setAktualniLokace(vychod.getCil());
        return vychod.getCil().dlouhyPopis();
    }

    @Override
    public String getNazev() { return "jdi"; }
}
