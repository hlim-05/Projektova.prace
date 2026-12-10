package Logika;

import java.io.IOException;

public class HerniPlan {
    private Lokace aktualniLokace;
    private final Promenne promenne = new Promenne();
    private final Inventar inventar = new Inventar(promenne);
    private final NacitaniDat nacitac = new NacitaniDat();
    private boolean vyhra = false;
    private boolean prohra = false;

    public HerniPlan() {
        try {
            nacitac.nactiPredmety();
            nacitac.nactiUkoly();
            nacitac.nactiPostavy();
            nacitac.nactiDialogy();
            nacitac.nactiLokace();
        } catch (IOException e) {
            throw new IllegalStateException("Nepodařilo se načíst data hry: " + e.getMessage(), e);
        }
        for (Lokace l : nacitac.getLokace()) {
            if (l.getCislo() == 1) {
                aktualniLokace = l;
                break;
            }
        }
        if (aktualniLokace == null) {
            throw new IllegalStateException("V datech chybí startovní lokace s číslem 1.");
        }
    }

    public Lokace getAktualniLokace() { return aktualniLokace; }
    public void setAktualniLokace(Lokace lokace) { this.aktualniLokace = lokace; }

    public Inventar getInventar() { return inventar; }

    public java.util.Collection<Ukol> getUkoly() {
        return nacitac.getUkoly().values();
    }

    public boolean isVyhra() { return vyhra || promenne.getOltarZapalen(); }
    public void setVyhra(boolean vyhra) { this.vyhra = vyhra; }

    public boolean isProhra() { return prohra; }
    public void setProhra(boolean prohra) { this.prohra = prohra; }

    public java.util.List<Lokace> getVsechnyLokace() { return nacitac.getLokace(); }

    public java.util.HashMap<String, Predmet> getVsechnyPredmety() { return nacitac.getPredmety(); }

    public java.util.Map<String, Ukol> getUkolyPodleId() { return nacitac.getUkoly(); }

    public Promenne getPromenne() { return promenne; }

    // Najde předmět podle klíčového slova (stejnou instanci, jakou drží svět)
    public Predmet najdiPredmet(String klicoveSlovo) {
        return nacitac.getPredmety().get(Predmet.normalizujNazev(klicoveSlovo));
    }
}
