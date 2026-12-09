package Logika;

public class Ukol {

    private final String nazev;
    private final String pozadovanyPredmet;
    private final Predmet odmena;
    private StavUkolu stav;

    public Ukol(String nazev, String pozadovanyPredmet, Predmet odmena) {
        this.nazev = nazev;
        this.pozadovanyPredmet = pozadovanyPredmet;
        this.odmena = odmena;
        this.stav = StavUkolu.NEZAHAJEN;
    }

    public String getNazev() {
        return nazev;
    }

    public String getPozadovanyPredmet() {
        return pozadovanyPredmet;
    }

    public Predmet getOdmena() {
        return odmena;
    }

    public StavUkolu getStav() {
        return stav;
    }

    public void zahaj() {
        if (stav == StavUkolu.NEZAHAJEN) {
            stav = StavUkolu.ZAHAJEN;
        }
    }

    public void spln() {
        stav = StavUkolu.SPLNEN;
    }
}