package Logika;

import java.util.ArrayList;

public class Lokace {
    private final int cislo;
    private final String nazev;
    private final String popis;
    private ArrayList<Predmet> predmety;
    private ArrayList<Predmet> skrytePredmety;

    public Lokace(int cislo, String nazev, String popis) {
        this.cislo = cislo;
        this.nazev = nazev;
        this.popis = popis;
        this.predmety = new ArrayList<>();
        this.skrytePredmety = new ArrayList<>();
    }

    public void pridejPredmet(Predmet predmet) {
        predmety.add(predmet);
    }

    public void pridejSkrytePredmety(Predmet predmet) {
        skrytePredmety.add(predmet);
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

    public ArrayList<Predmet> getSkrytePredmety(){
        return skrytePredmety;
    }
}