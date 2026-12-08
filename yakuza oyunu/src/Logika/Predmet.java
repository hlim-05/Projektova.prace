package Logika;

import java.util.ArrayList;

public class Predmet {

    private final ArrayList<String> klicoveSlovo;
    private final String nazev;
    private final boolean lzeVzit;
    private final String pouzitiNa;
    private final boolean zmiziPoPouziti;
    private final String textPoProzkoumani;

    public Predmet(ArrayList<String> klicoveSlovo, String nazev, boolean lzeVzit, String pouzitiNa, boolean zmiziPoPouziti, String textPoProzkoumani) {
        this.klicoveSlovo = klicoveSlovo;
        this.nazev = nazev;
        this.lzeVzit = lzeVzit;
        this.pouzitiNa = pouzitiNa;
        this.zmiziPoPouziti = zmiziPoPouziti;
        this.textPoProzkoumani = textPoProzkoumani;
    }

    public ArrayList<String> getKlicoveSlovo() {
        return klicoveSlovo;
    }

    public String getNazev() {
        return nazev;
    }

    public boolean getLzeVzit() {
        return lzeVzit;
    }

    public boolean getZmiziPoPouziti() {
        return zmiziPoPouziti;
    }

    public String getTextPoProzkoumani() {
        return textPoProzkoumani;
    }

    public String getPouzitiNa(){
        return pouzitiNa;
    }
}
