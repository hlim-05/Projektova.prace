package Logika;

public class PrikazDej {

    public String proved(String vec, String jmeno,
                         Inventar inventar, Lokace lokace) {

        Postava postava = lokace.najdiPostavu(jmeno);

        if (postava == null) {
            return "Taková postava tu není.";
        }

        Ukol ukol = postava.getUkol();

        if (ukol.getStav() == StavUkolu.SPLNEN) {
            return "Tento úkol už jsi splnil.";
        }

        Predmet predmet = inventar.najdiPredmet(vec);

        if (predmet == null) {
            return "Tento předmět nemáš.";
        }

        if (!predmet.odpovidaNazvu(ukol.getPozadovanyPredmet())) {
            return "Tento předmět postava nepotřebuje.";
        }

        inventar.odeberPredmet(predmet);
        inventar.pridejPredmet(ukol.getOdmena());

        ukol.spln();

        return postava.getNazev() + " přijal předmět "
                + predmet.getNazev() + ".\n"
                + "Získal jsi: "
                + ukol.getOdmena().getNazev() + ".\n"
                + "Úkol splněn!";
    }
}
