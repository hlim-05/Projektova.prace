package Logika;

import java.util.ArrayList;

public class Inventar {
    ArrayList<String> inventar = new ArrayList<String>();
    public Inventar() {
    }
    public void vezmi(String vec) {
        inventar.add(vec);
    }
    public String poloz(String vec) {
        if (inventar.contains(vec)) {
            inventar.remove(vec);
            return vec;
        }
        return null;
    }
    public String obsahuje() {
        String vypis = "Logika.Inventar obsahuje: ";
        for (String predmet : inventar) {
            vypis += predmet + " ";
        }
        return vypis;
    }
}
