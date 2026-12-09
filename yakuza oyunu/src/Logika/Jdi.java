package Logika;

import java.util.List;

public class Jdi {

    public static class VysledekPohybu {
        private final Lokace novaLokace;
        private final String zprava;

        public VysledekPohybu(Lokace novaLokace, String zprava) {
            this.novaLokace = novaLokace;
            this.zprava = zprava;
        }

        public Lokace getNovaLokace() {
            return novaLokace;
        }

        public String getZprava() {
            return zprava;
        }
    }

    public VysledekPohybu proved(String smer, Lokace aktualniLokace, List<Lokace> vsechnyLokace, Inventar inventar) {
        if (smer == null || smer.isBlank()) {
            return new VysledekPohybu(aktualniLokace, "Kam chceš jít?");
        }

        String hledanySmer = smer.trim().toLowerCase();
        Vychod vychod = aktualniLokace.najdiVychod(hledanySmer);

        if (vychod == null) {
            return new VysledekPohybu(aktualniLokace, "Tímto směrem jít nemůžeš.");
        }

        switch (vychod.getStav()) {
            case "volny":
                return presun(vychod.getCiloveCislo(), aktualniLokace, vsechnyLokace);

            case "tma":
                if (inventar.maPredmet(vychod.getPodminka())) {
                    return presun(vychod.getCiloveCislo(), aktualniLokace, vsechnyLokace);
                }
                return new VysledekPohybu(aktualniLokace, "Je tam tma, schody nevidíš.");

            case "zamceny":
                return new VysledekPohybu(aktualniLokace, "Dveře jsou zamčené.");

            case "heslo":
                return new VysledekPohybu(aktualniLokace, "Dveře jsou zajištěné zámkem na heslo.");

            default:
                return new VysledekPohybu(aktualniLokace, "Tímto směrem jít nemůžeš.");
        }
    }

    private VysledekPohybu presun(int ciloveCislo, Lokace aktualniLokace, List<Lokace> vsechnyLokace) {
        for (Lokace l : vsechnyLokace) {
            if (l.getCislo() == ciloveCislo) {
                return new VysledekPohybu(l, l.getNazev() + "\n" + l.getPopis());
            }
        }
        return new VysledekPohybu(aktualniLokace, "Tímto směrem jít nemůžeš.");
    }
}