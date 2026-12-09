package Logika;

public class PrikazPoloz implements IPrikaz {
    private final HerniPlan herniPlan;

    public PrikazPoloz(HerniPlan herniPlan) {
        this.herniPlan = herniPlan;
    }

    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "Co chceš položit?";
        }
        return herniPlan.getInventar().poloz(String.join(" ", parametry), herniPlan.getAktualniLokace());
    }

    @Override
    public String getNazev() {
        return "poloz";
    }
}
