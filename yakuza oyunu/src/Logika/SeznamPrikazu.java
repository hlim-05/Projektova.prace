package Logika;

import java.util.HashMap;
import java.util.Map;

public class SeznamPrikazu {
    private final Map<String, IPrikaz> prikazy = new HashMap<>();

    public void vlozPrikaz(IPrikaz prikaz) {
        prikazy.put(prikaz.getNazev(), prikaz);
    }

    public boolean jePlatnyPrikaz(String nazev) {
        return prikazy.containsKey(nazev);
    }

    public IPrikaz vratPrikaz(String nazev) {
        return prikazy.get(nazev);
    }

    public String vratNazvyPrikazu() {
        return String.join(" ", prikazy.keySet());
    }
}
