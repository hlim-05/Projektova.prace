package Logika;

import java.util.ArrayList;

public class Inventar {
    ArrayList<Predmet> inventar = new ArrayList<>();

    private final Promenne promenne;

    public Inventar() {
        this(new Promenne());
    }

    public Inventar(Promenne promenne) {
        this.promenne = promenne;
    }

    public String vezmi(String vec, Lokace lokace) {
        for (Predmet predmet : lokace.getPredmety()) {
            if (predmet.odpovidaNazvu(vec)) {
                if (!predmet.lzeVzit()) {
                    return "To nelze vzít.";
                }
                lokace.odeberPredmet(predmet);
                inventar.add(predmet);
                return "Vzal jsi " + predmet.getNazev() + ".";
            }
        }
        return "Nic takového tu není.";
    }

    public String poloz(String vec, Lokace lokace) {
        Predmet predmet = najdiPredmet(vec);
        if (predmet == null) {
            return "Tento předmět nemáš.";
        }
        inventar.remove(predmet);
        lokace.pridejPredmet(predmet);
        return "Položil jsi " + predmet.getNazev() + " na zem.";
    }

    public String inventar() {
        if (inventar.isEmpty()) {
            return "Nemáš u sebe nic.";
        }
        String vypis = "Inventar obsahuje: ";
        for (int i = 0; i < inventar.size(); i++) {
            vypis += inventar.get(i).getNazev();
            if (i < inventar.size() - 1) {
                vypis += ", ";
            }
        }
        return vypis;
    }

    public String prozkoumej(String vec, Lokace lokace) {
        Predmet predmet = najdiPredmet(vec);
        if (predmet != null) {
            return predmet.getTextPoProzkoumani();
        }
        predmet = najdiPredmet(vec, lokace.getPredmety());
        if (predmet == null) {
            return "Nic takového tu není.";
        }
        if (predmet.odpovidaNazvu("skrinka") && !promenne.getSkrinkaProzkoumana()
                && !lokace.getSkrytePredmety().isEmpty()) {
            Predmet skryty = lokace.getSkrytePredmety().removeFirst();
            lokace.pridejPredmet(skryty);
            promenne.setSkrinkaProzkoumana(true);
            return "Otevřel jsi skříňku. Uvnitř jsi našel " + skryty.getNazev() + ".";
        }
        return predmet.getTextPoProzkoumani();
    }

    public String pouzij(String vstup, Lokace lokace) {
        int oddelovac = vstup.indexOf(" na ");
        if (oddelovac >= 0) {
            return pouzij(vstup.substring(0, oddelovac), vstup.substring(oddelovac + 4), lokace);
        }
        if (maPredmet(vstup)) {
            return pouzij(vstup, null, lokace);
        }
        for (int mezera = vstup.lastIndexOf(' '); mezera > 0; mezera = vstup.lastIndexOf(' ', mezera - 1)) {
            String nazev = vstup.substring(0, mezera);
            if (maPredmet(nazev)) {
                return pouzij(nazev, vstup.substring(mezera + 1), lokace);
            }
        }
        return "Tento předmět nemáš.";
    }

    public String pouzij(String vec1, String vec2, Lokace lokace) {
        Predmet cinitel = najdiPredmet(vec1);
        if (cinitel == null) {
            return "Tento předmět nemáš.";
        }
        if (cinitel.odpovidaNazvu("pochoden") && vec2 == null) {
            if (promenne.getPochodenZapalena()) {
                return "Pochodeň už hoří.";
            }
            promenne.setPochodenZapalena(true);
            return "Zapálil jsi pochodeň.";
        }

        Predmet cil = najdiPredmet(vec2, lokace.getPredmety());
        if (cil == null) {
            return "Nic takového tu není.";
        }
        if (!cil.odpovidaNazvu(cinitel.getPouzitiNa())) {
            return "Toto na sebe nelze použít.";
        }
        if (cil.odpovidaNazvu("oltar") && cinitel.odpovidaNazvu("pecet")) {
            promenne.setOltarZapalen(true);
            return "Zažehl jsi plamen na oltáři.";
        }
        return "Použil jsi " + cinitel.getNazev() + " na " + cil.getNazev() + ".";
    }

    public Predmet najdiPredmet(String klicoveSlovo) {
        return najdiPredmet(klicoveSlovo, inventar);
    }

    private Predmet najdiPredmet(String klicoveSlovo, ArrayList<Predmet> predmety) {
        for (Predmet predmet : predmety) {
            if (predmet.odpovidaNazvu(klicoveSlovo)) {
                return predmet;
            }
        }
        return null;
    }

    public boolean odeberPredmet(Predmet predmet) {
        return inventar.remove(predmet);
    }

    public void pridejPredmet(Predmet predmet) {
        inventar.add(predmet);
    }

    public boolean maPredmet(String klicoveSlovo) {
        return najdiPredmet(klicoveSlovo) != null;
    }

    public boolean maSvetlo(String klicoveSlovo) {
        return promenne.getPochodenZapalena() && maPredmet(klicoveSlovo);
    }
}
