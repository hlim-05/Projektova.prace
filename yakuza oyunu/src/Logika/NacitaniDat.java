package Logika;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class NacitaniDat {
    private HashMap<String, Predmet> predmety = new HashMap<>();
    private ArrayList<Lokace> lokace = new ArrayList<>();

    public void nactiPredmety() throws IOException {
        List<String> radky = Files.readAllLines(Path.of("yakuza oyunu/Data/predmety.txt"));
        for (String radek : radky) {
            if (radek.isBlank() || radek.startsWith("#")) {
                continue;
            }
            String[] udaje = radek.split(";");

            Predmet predmet = new Predmet(
                    udaje[0],
                    udaje[1],
                    Boolean.parseBoolean(udaje[2]),
                    udaje[3],
                    Boolean.parseBoolean(udaje[4]),
                    udaje[5]
            );
            predmety.put(predmet.getKlicoveSlovo(), predmet);
        }
    }

    public void nactiLokace() throws IOException {
        List<String> radky = Files.readAllLines(Path.of("yakuza oyunu/Data/lokace.txt"));

        for (String radek : radky) {
            if (radek.isBlank() || radek.startsWith("#")) {
                continue;
            }
            String[] udaje = radek.split(";");

            Lokace novaLokace = new Lokace(
                    Integer.parseInt(udaje[0]),
                    udaje[1],
                    udaje[2]
            );

            if (!udaje[3].equals("none")) {
                String[] vychodyPole = udaje[3].split("\\|");
                for (String cast : vychodyPole) {
                    String[] data = cast.split(":");
                    String smer = data[0].trim().toLowerCase();
                    int cil = Integer.parseInt(data[1].trim());
                    String stav = data[2].trim().toLowerCase();
                    String podminka = data[3].trim();
                    novaLokace.pridejVychod(new Vychod(smer, cil, stav, podminka));
                }
            }

            if (!udaje[4].equals("none")) {
                String[] seznamPredmetu = udaje[4].split(",");
                for (String klic : seznamPredmetu) {
                    Predmet predmet = predmety.get(klic);
                    if (predmet != null) {
                        novaLokace.pridejPredmet(predmet);
                    }
                }
            }
            lokace.add(novaLokace);
        }
    }

    public ArrayList<Lokace> getLokace() {
        return lokace;
    }

    public HashMap<String, Predmet> getPredmety() {
        return predmety;
    }
}

