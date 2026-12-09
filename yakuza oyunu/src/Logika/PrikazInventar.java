package Logika;

public class PrikazInventar implements IPrikaz {
    private final HerniPlan herniPlan;

    public PrikazInventar(HerniPlan herniPlan) {
        this.herniPlan = herniPlan;
    }

    @Override
    public String provedPrikaz(String... parametry) {
        return herniPlan.getInventar().inventar();
    }

    @Override
    public String getNazev() {
        return "inventar";
    }
}