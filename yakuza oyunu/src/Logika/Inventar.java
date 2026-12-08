package Logika;

import java.util.ArrayList;

public class Inventar {
    ArrayList<Predmet> inventar = new ArrayList<>();
    private Promenne promenne;

    public Inventar(Promenne promenne){
        this.promenne = promenne;
    }

    public String vezmi(String vec, Lokace lokace){
        for (Predmet predmet : lokace.getPredmety()){
            if (odpovida(predmet, vec)){
                if (!predmet.getLzeVzit()) {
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
            if (odpovida(predmet, vec)){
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
            if (odpovida(predmet, vec)){
                return predmet.getTextPoProzkoumani();
            }
        }
        for (Predmet predmet : lokace.getPredmety())
            if (odpovida(predmet, vec)){
                if (odpovida(predmet, "skrinka")) {
                    if (!promenne.getSkrinkaProzkoumana()) {
                        promenne.setSkrinkaProzkoumana(true);
                        Predmet skryty = lokace.getSkrytePredmety().remove(0);
                        lokace.pridejPredmet(skryty);
                        return "Otevřel jsi skříňku. Uvnitř jsi našel " + skryty.getNazev() + ".";
                    }
                }
                return predmet.getTextPoProzkoumani();
            }
        return "Nic takového tu není.";
    }

    public String pouzij(String vec1, String vec2, Lokace lokace){
        Predmet cinitel = null;
        Predmet cil = null;
        for (Predmet predmet : inventar){
            if (odpovida(predmet, vec1)){
                cinitel = predmet;
                break;
            }
        }
        if (cinitel == null) {
            return "Tento předmět nemáš.";
        }

        if (odpovida(cinitel, "pochoden")) {
            if (promenne.getPochodenZapalena()) {
                return "Pochodeň už hoří.";
            }
            promenne.setPochodenZapalena(true);
            return "Zapálil jsi pochodeň.";
        }

        for (Predmet predmet : lokace.getPredmety())
            if (odpovida(predmet, vec2)){
                cil = predmet;
                break;
            }
        if(cil == null){
            return "Nic takového tu není.";
        }

        if(odpovida(cil,"oltar") && odpovida(cinitel,"pecet")){
            promenne.setOltarZapalen(true);
            return "Zažehl jsi plamen na oltáři.";
        }

        else{
            return "Toto na sebe nelze použít.";
        }
    }
    private boolean odpovida(Predmet predmet, String vec) {
        for (String slovo : predmet.getKlicoveSlovo()) {
            if (slovo.equals(vec)) {
                return true;
            }
        }
        return false;
    }
}
