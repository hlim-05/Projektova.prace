package Logika;

import java.util.ArrayList;

public class Inventar {
    ArrayList<Predmet> inventar = new ArrayList<>();

    public Inventar(){
    }

    public String vezmi(String vec, Lokace lokace){
        for (Predmet predmet : lokace.getPredmety()){
            if (predmet.getKlicoveSlovo().equals(vec)){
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

    public String poloz(String vec, Lokace lokace){
        for (Predmet predmet : inventar){
            if (predmet.getKlicoveSlovo().equals(vec)){
                inventar.remove(predmet);
                lokace.pridejPredmet(predmet);
                return "Položil jsi " + predmet.getNazev() + " na zem.";
            }
        }
        return "Tento předmět nemáš.";
    }

    public String inventar(){
        if (inventar.isEmpty()){
            return "Nemáš u sebe nic.";
        }
        String vypis = "Inventar obsahuje: ";
        for (int i = 0; i < inventar.size(); i++){
            vypis += inventar.get(i).getNazev();
            if (i < inventar.size() - 1) {
                vypis += ", ";
            }
        }
        return vypis;
    }

    public String prozkoumej(String vec, Lokace lokace){
        for (Predmet predmet : inventar){
            if (predmet.getKlicoveSlovo().equals(vec)){
                return predmet.getTextPoProzkoumani();
            }
        }
        for (Predmet predmet : lokace.getPredmety())
            if (predmet.getKlicoveSlovo().equals(vec)){
                return predmet.getTextPoProzkoumani();
            }
        return "Nic takového tu není.";
    }
}
