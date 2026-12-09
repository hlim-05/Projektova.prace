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

        return herniPlan.getInventar().pouzij(
                parametry[0],
                parametry[1],
                herniPlan.getAktualniLokace()
        );
    }

    @Override
    public String getNazev() {
        return "pouzij";
    }
}