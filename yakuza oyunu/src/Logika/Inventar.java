package Logika;

import java.util.ArrayList;

public class Inventar {
    ArrayList<Predmet> inventar = new ArrayList<>();

    public Inventar() {
    }

    public String vezmi(String vec, Lokace lokace) {
        for (Predmet predmet : lokace.getPredmety()) {
            if (predmet.getKlicoveSlovo().equals(vec)) {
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
        for (Predmet predmet : inventar) {
            if (predmet.getKlicoveSlovo().equals(vec)) {
                inventar.remove(predmet);
                lokace.pridejPredmet(predmet);
                return "Položil jsi " + predmet.getNazev() + " na zem.";
            }
        }
        return "Tento předmět nemáš.";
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
        for (Predmet predmet : inventar) {
            if (predmet.getKlicoveSlovo().equals(vec)) {
                return predmet.getTextPoProzkoumani();
            }
        }
        for (Predmet predmet : lokace.getPredmety())
            if (predmet.getKlicoveSlovo().equals(vec)) {
                return predmet.getTextPoProzkoumani();
            }
        return "Nic takového tu není.";
    }

    public String pouzij(String vec1, String vec2, Lokace lokace) {
        Predmet cinitel = null;
        Predmet cil = null;
        for (Predmet predmet : inventar) {
            if (predmet.getKlicoveSlovo().equals(vec1)) {
                cinitel = predmet;
            } else {
                return "Tento předmět nemáš.";
            }
        }
        for (Predmet predmet : lokace.getPredmety())
            if (predmet.getKlicoveSlovo().equals(vec2)) {
                cil = predmet;
            } else {
                return "Nic takového tu není.";
            }
        if (cinitel.getPouzitiNa().equals(cil.getKlicoveSlovo())) {
            return "Použil jsi " + cinitel.getNazev() + " na " + cil.getNazev() + ".";
        } else {
            return "Toto na sebe nelze použít.";
        }
    }

    public Predmet najdiPredmet(String klicoveSlovo) {
        for (Predmet predmet : inventar) {
            if (predmet.getKlicoveSlovo().equals(klicoveSlovo)) {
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
    public boolean maPredmet(String klicoveSlovo) {
        for (Predmet p : inventar) {
            if (p.getKlicoveSlovo().equals(klicoveSlovo)) {
                return true;
            }
        }
        return false;
    }
}
