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
        HashMap<Integer, Lokace> podleCisla = new HashMap<>();

        // 1. průchod: vytvoří lokace a rozmístí předměty
        for (String radek : radky) {
            if (radek.isBlank() || radek.startsWith("#")) continue;
            String[] udaje = radek.split(";");

            Lokace novaLokace = new Lokace(Integer.parseInt(udaje[0]), udaje[1], udaje[2]);

            if (!udaje[4].equals("none")) {
                for (String klic : udaje[4].split(",")) {
                    Predmet predmet = predmety.get(klic);
                    if (predmet != null) novaLokace.pridejPredmet(predmet);
                }
            }
            lokace.add(novaLokace);
            podleCisla.put(novaLokace.getCislo(), novaLokace);
        }
        // 2. průchod: propojí lokace východy (cíl už musí existovat)
        for (String radek : radky) {
            if (radek.isBlank() || radek.startsWith("#")) {
                continue;
            }
            String[] udaje = radek.split(";");
            if (udaje[3].equals("none")) {
                continue;
            }
            Lokace odkud = podleCisla.get(Integer.parseInt(udaje[0]));
            for (String vychodText : udaje[3].split("\\|")) {
                String[] cast = vychodText.split(":");   // smer:cislo:stav:podminka
                Smer smer = Smer.zTextu(cast[0]);
                Lokace kam = podleCisla.get(Integer.parseInt(cast[1]));
                StavVychodu stav = StavVychodu.valueOf(cast[2].toUpperCase());
                String podminka = cast[3].equals("none") ? null : cast[3];
                odkud.setVychod(smer, new Vychod(kam, stav, podminka));
            }
        }
    }

    public ArrayList<Lokace> getLokace() {
        return lokace;
    }

    public HashMap<String, Predmet> getPredmety() {
        return predmety;
    }
}

