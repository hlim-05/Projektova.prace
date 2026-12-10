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

    private HashMap<String, Ukol> ukoly = new HashMap<>();
    private HashMap<String, Postava> postavy = new HashMap<>();

    public void nactiPredmety() throws IOException {
        List<String> radky = Files.readAllLines(Path.of("yakuza oyunu/Data/predmety.txt"));
        for (String radek : radky) {
            if (radek.isBlank() || radek.startsWith("#")) {
                continue;
            }
            String[] udaje = radek.split(";",-1);

            List<String> klicovaSlova = new ArrayList<>();

            for (String slovo : udaje[0].split(",")) {
                klicovaSlova.add(slovo.trim());
            }

            Predmet predmet = new Predmet(
                    klicovaSlova,
                    udaje[1],
                    Boolean.parseBoolean(udaje[2]),
                    udaje[3],
                    Boolean.parseBoolean(udaje[4]),
                    udaje[5],
                    udaje[6]
            );

            for (String slovo : predmet.getKlicovaSlova()) {
                predmety.put(Predmet.normalizujNazev(slovo), predmet);
            }
        }

        for (String radek : radky) {
            if (radek.isBlank() || radek.startsWith("#")) {
                continue;
            }

            String[] udaje = radek.split(";", -1);

            // Klíč samotného předmětu, například "stul"
            String klicPredmetu = udaje[0].split(",")[0].trim();

            // Klíč skrytého předmětu, například "ryzova koule"
            String skrytyKlic = udaje[7].trim();

            if (!skrytyKlic.equalsIgnoreCase("nic")
                    && !skrytyKlic.equalsIgnoreCase("none")) {

                Predmet predmet = predmety.get(
                        Predmet.normalizujNazev(klicPredmetu)
                );

                Predmet skrytyPredmet = predmety.get(
                        Predmet.normalizujNazev(skrytyKlic)
                );

                if (predmet == null || skrytyPredmet == null) {
                    throw new IOException(
                            "Nepodařilo se propojit skrytý předmět: " + skrytyKlic
                    );
                }

                predmet.setSkrytyPredmet(skrytyPredmet);

                System.out.println(
                        predmet.getNazev() + " skrývá: " + skrytyPredmet.getNazev()
                );
            }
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
                    Predmet predmet = predmety.get(Predmet.normalizujNazev(klic));
                    if (predmet != null) novaLokace.pridejPredmet(predmet);
                }
            }
            if (!udaje[5].equals("none")) {
                String[] seznamPostav = udaje[5].split(",");

                for (String klic : seznamPostav) {
                    Postava postava = postavy.get(klic);

                    if (postava != null) {
                        novaLokace.pridejPostavu(postava);
                    }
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
    public void nactiUkoly() throws IOException {
        List<String> radky = Files.readAllLines(
                Path.of("yakuza oyunu/Data/ukoly.txt"));

        for (String radek : radky) {
            if (radek.isBlank() || radek.startsWith("#")) {
                continue;
            }

            String[] udaje = radek.split(";");

            Predmet odmena = predmety.get(Predmet.normalizujNazev(udaje[3]));

            if (odmena == null) {
                throw new IOException("Neznámá odměna: " + udaje[3]);
            }

            Ukol ukol = new Ukol(
                    udaje[1],
                    udaje[2],
                    odmena
            );

            ukoly.put(udaje[0], ukol);
        }
    }
    public void nactiPostavy() throws IOException {
        List<String> radky = Files.readAllLines(
                Path.of("yakuza oyunu/Data/postavy.txt"));

        for (String radek : radky) {
            if (radek.isBlank() || radek.startsWith("#")) {
                continue;
            }

            String[] udaje = radek.split(";");

            Ukol ukol = ukoly.get(udaje[3]);

            if (ukol == null) {
                throw new IOException("Neznámý úkol: " + udaje[3]);
            }

            Postava postava = new Postava(
                    udaje[0],
                    udaje[1],
                    udaje[2],
                    ukol
            );

            postavy.put(postava.getKlicoveSlovo(), postava);
        }
    }
    public void nactiDialogy() throws IOException {
        List<String> radky = Files.readAllLines(
                Path.of("yakuza oyunu/Data/dialogy.txt"));

        for (String radek : radky) {
            if (radek.isBlank() || radek.startsWith("#")) {
                continue;
            }

            String[] udaje = radek.split(";");

            Postava postava = postavy.get(udaje[0]);

            if (postava == null) {
                throw new IOException("Neznámá postava: " + udaje[0]);
            }

            StavUkolu stav = StavUkolu.valueOf(udaje[1]);
            int volba = Integer.parseInt(udaje[2]);

            if (volba == 0) {
                Dialog dialog = new Dialog(udaje[3]);
                postava.pridejDialog(stav, dialog);
            } else {
                Dialog dialog = postava.getDialog(stav);

                if (dialog == null) {
                    throw new IOException("Chybí úvod dialogu.");
                }

                dialog.pridejMoznost(
                        udaje[3],
                        udaje[4],
                        udaje[5]
                );
            }
        }
    }
    public HashMap<String, Ukol> getUkoly() {
        return ukoly;
    }
}
