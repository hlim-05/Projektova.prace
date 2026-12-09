package Logika;

import java.text.Normalizer;

public class Hra implements IHra {

    private final HerniPlan herniPlan;
    private final SeznamPrikazu platnePrikazy;
    private boolean konec = false;

    public Hra() {
        herniPlan = new HerniPlan();
        platnePrikazy = new SeznamPrikazu();
        platnePrikazy.vlozPrikaz(new PrikazKonec(this));
        platnePrikazy.vlozPrikaz(new PrikazJdi(herniPlan));
        platnePrikazy.vlozPrikaz(new PrikazVezmi(herniPlan));
        platnePrikazy.vlozPrikaz(new PrikazInventar(herniPlan));
        platnePrikazy.vlozPrikaz(new PrikazPoloz(herniPlan));
        platnePrikazy.vlozPrikaz(new PrikazProzkoumej(herniPlan));
        platnePrikazy.vlozPrikaz(new PrikazPouzij(herniPlan));
        // sem přidat další příkazy
    }

    @Override
    public String vratUvitani() {
        return herniPlan.getAktualniLokace().dlouhyPopis();
    }

    @Override
    public String vratEpilog() {
        if (herniPlan.isVyhra()) return "Plamen se znovu rozhořel. VYHRÁL JSI!";
        if (herniPlan.isProhra()) return "Dveře se navždy zapečetily. Prohrál jsi.";
        return "Hra byla ukončena.";
    }

    @Override
    public boolean konecHry() {
        return konec || herniPlan.isVyhra() || herniPlan.isProhra();
    }

    void setKonec(boolean konec) { this.konec = konec; }

    @Override
    public String zpracujPrikaz(String radek) {
        String[] slova = normalizuj(radek).split("\\s+");
        String nazevPrikazu = slova[0];
        if (nazevPrikazu.isEmpty()) {
            return "Napiš nějaký příkaz.";
        }
        String[] parametry = new String[slova.length - 1];
        System.arraycopy(slova, 1, parametry, 0, parametry.length);

        if (!platnePrikazy.jePlatnyPrikaz(nazevPrikazu)) {
            return "Tomu nerozumím. Seznam příkazů zobrazíš příkazem nápověda.";
        }
        return platnePrikazy.vratPrikaz(nazevPrikazu).provedPrikaz(parametry);
    }

    // Malá písmena a bez diakritiky: "Jdi VÝCHOD" -> "jdi vychod"
    private String normalizuj(String radek) {
        return Normalizer.normalize(radek, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "").trim().toLowerCase();
    }

    @Override
    public HerniPlan getHerniPlan() { return herniPlan; }
}