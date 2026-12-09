package Logika;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Lokace {
    private final int cislo;
    private final String nazev;
    private final String popis;
    private ArrayList<Predmet> predmety;
    private final Map<Smer, Vychod> vychody = new EnumMap<>(Smer.class);

    public Lokace(int cislo, String nazev, String popis) {
        this.cislo = cislo;
        this.nazev = nazev;
        this.popis = popis;
        this.predmety = new ArrayList<>();
    }

    public void pridejPredmet(Predmet predmet) {
        predmety.add(predmet);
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

    public void setVychod(Smer smer, Vychod vychod) {
        vychody.put(smer, vychod);
    }

    public Vychod getVychod(Smer smer) {
        return vychody.get(smer);
    }

    public String dlouhyPopis() {
        String smery = vychody.keySet().stream()
                .map(Smer::getText)
                .collect(Collectors.joining(", "));
        return nazev.toUpperCase() + "\n" + popis + "\nVýchody: " + smery;
    }
}