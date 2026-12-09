package Logika;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;

public class Hra {
    Inventar inventar = new Inventar();
    private List<Lokace> vsechnyLokace = new ArrayList<>();
    private final Jdi jdi = new Jdi();
    private final RozhledniSe rozhledniSe = new RozhledniSe();
    private final Napoveda napoveda = new Napoveda();
    Lokace lokace;
    public Hra(){
        System.out.println(System.getProperty("user.dir"));
        NacitaniDat nacitac = new NacitaniDat();
        try {
            nacitac.nactiPredmety();
            nacitac.nactiLokace();
            vsechnyLokace = nacitac.getLokace();
            for (Lokace l : nacitac.getLokace()) {
                if (l.getCislo() == 1) {
                    lokace = l;
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String zpracuj(String radek) {
        try {
            String vstup = normalizuj(radek);
            String[] prikaz = vstup.split("\\s+", 2);

            if (vstup.equals("rozhledni se")) {
                return rozhledniSe.proved(lokace);
            }

            else if (vstup.equals("napoveda")) {
                return napoveda.proved(lokace);
            }

            else if (prikaz[0].equals("inventar")) {
                return inventar.inventar();
            }
            else if (prikaz[0].equals("poloz")) {
                return inventar.poloz(prikaz[1], lokace);
            }
            else if (prikaz[0].equals("vezmi")) {
                return inventar.vezmi(prikaz[1], lokace);
            }
            else if (prikaz[0].equals("prozkoumej")) {
                return inventar.prozkoumej(prikaz[1], lokace);
            }
            else if (prikaz[0].equals("pouzij")) {
                String[] objekty = prikaz[1].split(" ");
                return inventar.pouzij(objekty[0], objekty[1], lokace);
            }
            else if (prikaz[0].equals("jdi")) {
                if (prikaz.length < 2 || prikaz[1].isBlank()) {
                    return "Kam chceš jít?";
                }
                Jdi.VysledekPohybu vysledek = jdi.proved(prikaz[1], lokace, vsechnyLokace, inventar);
                lokace = vysledek.getNovaLokace();
                return vysledek.getZprava();
            }
            return "Neznamy prikaz.";
        } catch (Exception e) {
            return "Neznamy prikaz.";
        }
    }
    private String normalizuj(String text) {
        if (text == null) {
            return "";
        }
        return Normalizer.normalize(text.trim().toLowerCase(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");
    }
}