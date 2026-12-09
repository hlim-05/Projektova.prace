package Logika;

public class PrikazRozhledniSe implements IPrikaz {
    private final HerniPlan herniPlan;

    public PrikazRozhledniSe(HerniPlan herniPlan) {
        this.herniPlan = herniPlan;
    }

    @Override
    public String provedPrikaz(String... parametry) {
        return herniPlan.getAktualniLokace().dlouhyPopis();
    }

    @Override
    public String getNazev() {
        return "rozhledni";
    }
}
