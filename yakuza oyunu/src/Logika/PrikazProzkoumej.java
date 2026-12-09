package Logika;

public class PrikazProzkoumej implements IPrikaz {
    private final HerniPlan herniPlan;

    public PrikazProzkoumej(HerniPlan herniPlan) {
        this.herniPlan = herniPlan;
    }

    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "Co chceš prozkoumat?";
        }

        return herniPlan.getInventar().prozkoumej(
                String.join(" ", parametry),
                herniPlan.getAktualniLokace()
        );
    }

    @Override
    public String getNazev() {
        return "prozkoumej";
    }
}
