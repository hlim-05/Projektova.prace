package Logika;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// Ukládá a načítá jen to, co se během hry mění. Pevná data (popisy, texty) zůstávají v Data/.
public class UlozeniHry {

    private static final String PRAZDNO = "none";

    public static void uloz(HerniPlan plan, Path soubor) throws IOException {
        List<String> radky = new ArrayList<>();
        radky.add("# Ulozena hra: jen zmeny oproti vychozimu svetu");
        radky.add("poloha;" + plan.getAktualniLokace().getCislo());
        radky.add("inventar;" + seznam(plan.getInventar().getPredmety()));

        for (Lokace lokace : plan.getVsechnyLokace()) {
            radky.add("lokace;" + lokace.getCislo()
                    + ";" + seznam(lokace.getPredmety())
                    + ";" + seznam(lokace.getSkrytePredmety()));
            for (Smer smer : lokace.getSmery()) {
                radky.add("vychod;" + lokace.getCislo()
                        + ";" + smer.name()
                        + ";" + lokace.getVychod(smer).getStav().name());
            }
        }
        for (Predmet predmet : new java.util.HashSet<>(plan.getVsechnyPredmety().values())) {
            radky.add("predmet;"
                    + predmet.getKlicoveSlovo()
                    + ";"
                    + predmet.getProzkouman());
        }
        for (Map.Entry<String, Ukol> zaznam : plan.getUkolyPodleId().entrySet()) {
            radky.add("ukol;" + zaznam.getKey() + ";" + zaznam.getValue().getStav().name());
        }

        Promenne promenne = plan.getPromenne();
        radky.add("promenna;oltarZapalen;" + promenne.getOltarZapalen());
        radky.add("promenna;spatnePokusy;" + promenne.getSpatnePokusy());

        Files.write(soubor, radky, StandardCharsets.UTF_8);
    }

    // Očekává čerstvě vytvořený HerniPlan (výchozí svět) a uplatní na něj uložené změny.
    public static void nacti(HerniPlan plan, Path soubor) throws IOException {
        for (String radek : Files.readAllLines(soubor, StandardCharsets.UTF_8)) {
            if (radek.isBlank() || radek.startsWith("#")) {
                continue;
            }
            String[] udaje = radek.split(";", -1);
            switch (udaje[0]) {
                case "poloha" -> plan.setAktualniLokace(najdiLokaci(plan, udaje[1]));
                case "inventar" -> {
                    for (Predmet predmet : predmety(plan, udaje[1])) {
                        plan.getInventar().pridejPredmet(predmet);
                    }
                }
                case "lokace" -> {
                    Lokace lokace = najdiLokaci(plan, udaje[1]);
                    lokace.getPredmety().clear();
                    lokace.getPredmety().addAll(predmety(plan, udaje[2]));
                    lokace.getSkrytePredmety().clear();
                    lokace.getSkrytePredmety().addAll(predmety(plan, udaje[3]));
                }
                case "vychod" -> {
                    Vychod vychod = najdiLokaci(plan, udaje[1]).getVychod(Smer.valueOf(udaje[2]));
                    if (vychod == null) {
                        throw new IOException("Neznámý východ: " + radek);
                    }
                    vychod.setStav(StavVychodu.valueOf(udaje[3]));
                }
                case "ukol" -> {
                    Ukol ukol = plan.getUkolyPodleId().get(udaje[1]);
                    if (ukol == null) {
                        throw new IOException("Neznámý úkol: " + udaje[1]);
                    }
                    StavUkolu stav = StavUkolu.valueOf(udaje[2]);
                    if (stav == StavUkolu.ZAHAJEN) {
                        ukol.zahaj();
                    } else if (stav == StavUkolu.SPLNEN) {
                        ukol.spln();
                    }
                }
                case "predmet" -> {
                    Predmet predmet = plan.najdiPredmet(udaje[1]);
                    if (predmet == null) {
                        throw new IOException("Neznámý předmět: " + udaje[1]);
                    }
                    predmet.setProzkouman(Boolean.parseBoolean(udaje[2]));
                }
                case "promenna" -> nastavPromennou(plan.getPromenne(), udaje[1], udaje[2]);
                default -> throw new IOException("Neznámý řádek v uložené hře: " + radek);
            }
        }
    }

    private static void nastavPromennou(Promenne promenne, String nazev, String hodnota) throws IOException {
        switch (nazev) {
            case "oltarZapalen" -> promenne.setOltarZapalen(Boolean.parseBoolean(hodnota));
            case "spatnePokusy" -> promenne.setSpatnePokusy(Integer.parseInt(hodnota));
            default -> throw new IOException("Neznámá proměnná: " + nazev);
        }
    }

    // předměty -> "koule,pochoden" nebo "none"
    private static String seznam(List<Predmet> predmety) {
        if (predmety.isEmpty()) {
            return PRAZDNO;
        }
        return predmety.stream()
                .map(Predmet::getKlicoveSlovo)
                .collect(Collectors.joining(","));
    }

    // "koule,pochoden" nebo "none" -> seznam předmětů z výchozího světa
    private static List<Predmet> predmety(HerniPlan plan, String text) throws IOException {
        List<Predmet> vysledek = new ArrayList<>();
        if (text.equals(PRAZDNO)) {
            return vysledek;
        }
        for (String klic : text.split(",")) {
            Predmet predmet = plan.najdiPredmet(klic);
            if (predmet == null) {
                throw new IOException("Neznámý předmět: " + klic);
            }
            vysledek.add(predmet);
        }
        return vysledek;
    }

    private static Lokace najdiLokaci(HerniPlan plan, String cislo) throws IOException {
        int c = Integer.parseInt(cislo);
        for (Lokace lokace : plan.getVsechnyLokace()) {
            if (lokace.getCislo() == c) {
                return lokace;
            }
        }
        throw new IOException("Neznámá lokace: " + cislo);
    }
}
