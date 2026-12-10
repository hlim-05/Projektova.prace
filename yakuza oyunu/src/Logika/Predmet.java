package Logika;

import java.text.Normalizer;
import java.util.List;
import java.util.Locale;

public class Predmet {

    private final List<String> klicovaSlova;
    private final String nazev;
    private final boolean lzeVzit;
    private final String pouzitiNa;
    private final boolean zmiziPoPouziti;
    private final String textPredProzkoumani;
    private final String textPoProzkoumani;
    private Predmet skrytyPredmet;
    private boolean prozkouman = false;

    public Predmet(List<String> klicovaSlova, String nazev, boolean lzeVzit, String pouzitiNa, boolean zmiziPoPouziti, String textPredProzkoumani, String textPoProzkoumani) {
        this.klicovaSlova = List.copyOf(klicovaSlova);
        this.nazev = nazev;
        this.lzeVzit = lzeVzit;
        this.pouzitiNa = pouzitiNa;
        this.zmiziPoPouziti = zmiziPoPouziti;
        this.textPredProzkoumani = textPredProzkoumani;
        this.textPoProzkoumani = textPoProzkoumani;
    }

    public Predmet(String klicoveSlovo, String nazev, boolean lzeVzit,
                   String pouzitiNa, boolean zmiziPoPouziti,
                   String textPredProzkoumani, String textPoProzkoumani) {

        this(List.of(klicoveSlovo), nazev, lzeVzit, pouzitiNa,
                zmiziPoPouziti, textPredProzkoumani, textPoProzkoumani);
    }

    public String getKlicoveSlovo() {
        return klicovaSlova.getFirst();
    }

    public List<String> getKlicovaSlova() {
        return klicovaSlova;
    }

    public boolean odpovidaNazvu(String hledanyNazev) {
        if (hledanyNazev == null) {
            return false;
        }
        String normalizovanyNazev = normalizujNazev(hledanyNazev);
        return klicovaSlova.stream()
                .map(Predmet::normalizujNazev)
                .anyMatch(normalizovanyNazev::equals);
    }

    static String normalizujNazev(String nazev) {
        return Normalizer.normalize(nazev.trim().toLowerCase(Locale.ROOT), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");
    }

    public String getNazev() {
        return nazev;
    }

    public boolean lzeVzit() {
        return lzeVzit;
    }

    public boolean getZmiziPoPouziti() {
        return zmiziPoPouziti;
    }

    public String getTextPoProzkoumani() {
        return textPoProzkoumani;
    }

    public String getTextPredProzkoumani() {
        return textPredProzkoumani;
    }

    public String getPouzitiNa(){
        return pouzitiNa;
    }

    public Predmet getSkrytyPredmet() {
        return skrytyPredmet;
    }

    public void setSkrytyPredmet(Predmet skrytyPredmet) {
        this.skrytyPredmet = skrytyPredmet;
    }

    public boolean getProzkouman() {
        return prozkouman;
    }

    public void setProzkouman(boolean prozkouman) {
        this.prozkouman = prozkouman;
    }
}
