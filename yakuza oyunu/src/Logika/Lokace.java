package Logika;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.Objects;

public class Lokace {
    private final int cislo;
    private final String nazev;
    private final String popis;
    private ArrayList<Predmet> predmety;
    private final Map<Smer, Vychod> vychody = new EnumMap<>(Smer.class);

    private final ArrayList<Predmet> skrytePredmety = new ArrayList<>();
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

    public void pridejSkrytePredmety(Predmet predmet) {
        skrytePredmety.add(predmet);
    }

    public ArrayList<Predmet> getSkrytePredmety() {
        return skrytePredmety;
    }

    public java.util.Set<Smer> getSmery() {
        return java.util.Collections.unmodifiableSet(vychody.keySet());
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
        String viditelnePredmety = predmety.stream()
                .filter(Objects::nonNull).map(Predmet::getNazev).collect(Collectors.joining(", "));
        String pritomnePostavy = postavy.stream()
                .map(Postava::getNazev).collect(Collectors.joining(", "));
        return nazev + "\n" + popis
                + "\nPředměty: " + viditelnePredmety
                + "\nPostavy: " + pritomnePostavy
                + "\nVýchody: " + smery;
    }
}
