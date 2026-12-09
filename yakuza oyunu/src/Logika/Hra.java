package Logika;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;

public class Hra {
    Inventar inventar = new Inventar(new Promenne());
    private List<Lokace> vsechnyLokace = new ArrayList<>();
    private final Jdi jdi = new Jdi();
    private final RozhledniSe rozhledniSe = new RozhledniSe();
    private final Napoveda napoveda = new Napoveda();
    Lokace lokace;
    private final PrikazMluv prikazMluv = new PrikazMluv();
    private final PrikazDej prikazDej = new PrikazDej();
    private final PrikazUkol prikazUkol = new PrikazUkol();
    private final NacitaniDat nacitac = new NacitaniDat();

    public Hra() {
        System.out.println(System.getProperty("user.dir"));
        try {
            nacitac.nactiPredmety();
            nacitac.nactiUkoly();
            nacitac.nactiPostavy();
            nacitac.nactiDialogy();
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
            if (prikazMluv.getAktivniPostava() != null) {
                if (radek.trim().matches("[0-9]+")) {
                    return prikazMluv.zpracujVolbu(
                            Integer.parseInt(radek.trim()));
                }

                prikazMluv.ukonciDialog();
            }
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
            } else if (prikaz[0].equals("poloz")) {
                return inventar.poloz(prikaz[1], lokace);
            } else if (prikaz[0].equals("vezmi")) {
                return inventar.vezmi(prikaz[1], lokace);
            } else if (prikaz[0].equals("prozkoumej")) {
                return inventar.prozkoumej(prikaz[1], lokace);
            } else if (prikaz[0].equals("pouzij")) {
                return inventar.pouzij(prikaz[1], lokace);
            } else if (prikaz[0].equals("mluv")) {
                if (prikaz.length < 2) {
                    return "S kým chceš mluvit?";
                }

                return prikazMluv.proved(prikaz[1], lokace);
            } else if (prikaz[0].equals("dej")) {
                if (prikaz.length < 2) {
                    return "Co a komu chceš dát?";
                }

                String argumenty = prikaz[1];
                int mezera = argumenty.lastIndexOf(' ');

                if (mezera < 0) {
                    return "Použij příkaz: dej predmet postava";
                }

                return prikazDej.proved(
                        argumenty.substring(0, mezera),
                        argumenty.substring(mezera + 1),
                        inventar,
                        lokace
                );
            } else if (prikaz[0].equals("ukol")) {
                return prikazUkol.proved(nacitac.getUkoly().values());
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
                .replaceAll("\\p{M}", "")
                .replaceAll("\\s+", " ");
    }
}
