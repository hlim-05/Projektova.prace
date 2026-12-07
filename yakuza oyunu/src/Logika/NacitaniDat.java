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
                    udaje[2],
                    Boolean.parseBoolean(udaje[3]),
                    udaje[4],
                    Boolean.parseBoolean(udaje[5]),
                    udaje[6]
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

