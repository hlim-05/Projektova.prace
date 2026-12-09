package Logika;

import java.util.ArrayList;

public class Lokace {
    private final int cislo;
    private final String nazev;
    private final String popis;
    private final ArrayList<Predmet> predmety;
    private final ArrayList<Predmet> skrytePredmety = new ArrayList<>();
    private final ArrayList<Vychod> vychody = new ArrayList<>();
    private final ArrayList<Postava> postavy = new ArrayList<>();

    public Lokace(int cislo, String nazev, String popis) {
        this.cislo = cislo;
        this.nazev = nazev;
        this.popis = popis;
        this.predmety = new ArrayList<>();
    }

    public void pridejPredmet(Predmet predmet) {
        predmety.add(predmet);
    }

    public void pridejSkrytePredmety(Predmet predmet) {
        skrytePredmety.add(predmet);
    }

    public ArrayList<Predmet> getSkrytePredmety() {
        return skrytePredmety;
    }

    public ArrayList<Predmet> getPredmety() {
        return predmety;
    }

    public boolean odeberPredmet(Predmet predmet) {
        return predmety.remove(predmet);
    }

    public int getCislo() {
        return cislo;
    }

    public String getNazev() {
        return nazev;
    }

    public String getPopis() {
        return popis;
    }
    public void pridejPostavu(Postava postava) {
        postavy.add(postava);
    }

    public ArrayList<Postava> getPostavy() {
        return postavy;
    }

    public Postava najdiPostavu(String klicoveSlovo) {
        for (Postava postava : postavy) {
            if (postava.getKlicoveSlovo().equals(klicoveSlovo)) {
                return postava;
            }
        }
        return null;
    }

    public void pridejVychod(Vychod vychod) {
        vychody.add(vychod);
    }

    public ArrayList<Vychod> getVychody() {
        return vychody;
    }

    public Vychod najdiVychod(String smer) {
        for (Vychod v : vychody) {
            if (v.getSmer().equals(smer)) {
                return v;
            }
        }
        return null;
    }
}
