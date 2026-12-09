package Logika;

import java.io.IOException;

public class HerniPlan {
    private Lokace aktualniLokace;
    private final Inventar inventar = new Inventar();
    private boolean vyhra = false;
    private boolean prohra = false;

    public HerniPlan() {
        NacitaniDat nacitac = new NacitaniDat();
        try {
            nacitac.nactiPredmety();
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

    public boolean isVyhra() { return vyhra; }
    public void setVyhra(boolean vyhra) { this.vyhra = vyhra; }

    public boolean isProhra() { return prohra; }
    public void setProhra(boolean prohra) { this.prohra = prohra; }
}