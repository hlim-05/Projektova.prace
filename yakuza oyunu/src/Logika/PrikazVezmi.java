package Logika;

public class PrikazVezmi implements IPrikaz {
    private final HerniPlan herniPlan;

    public PrikazVezmi(HerniPlan herniPlan) {
        this.herniPlan = herniPlan;
    }

    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "Co chceš vzít?";
        }
        return herniPlan.getInventar().vezmi(String.join(" ", parametry), herniPlan.getAktualniLokace());
    }

    @Override
    public String getNazev() {
        return "vezmi";
    }
}
