package Logika;

import java.util.HashMap;

public class Postava {

    private final String klicoveSlovo;
    private final String nazev;
    private final String popis;
    private final Ukol ukol;

    private final HashMap<StavUkolu, Dialog> dialogy = new HashMap<>();

    public Postava(String klicoveSlovo, String nazev,
                   String popis, Ukol ukol) {
        this.klicoveSlovo = klicoveSlovo;
        this.nazev = nazev;
        this.popis = popis;
        this.ukol = ukol;
    }

    public String getKlicoveSlovo() {
        return klicoveSlovo;
    }

    public String getNazev() {
        return nazev;
    }

    public String getPopis() {
        return popis;
    }

    public Ukol getUkol() {
        return ukol;
    }

    public void pridejDialog(StavUkolu stav, Dialog dialog) {
        dialogy.put(stav, dialog);
    }

    public Dialog getDialog(StavUkolu stav) {
        return dialogy.get(stav);
    }
}