package Logika;

public class PrikazDej implements IPrikaz {

    private final HerniPlan herniPlan;

    public PrikazDej(HerniPlan herniPlan) {
        this.herniPlan = herniPlan;
    }

    public PrikazDej() {
        this(null);
    }

    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length < 2) {
            return "Co a komu chceš dát?";
        }
        String vstup = String.join(" ", parametry);
        int mezera = vstup.lastIndexOf(' ');
        return proved(vstup.substring(0, mezera), vstup.substring(mezera + 1),
                herniPlan.getInventar(), herniPlan.getAktualniLokace());
    }

    @Override
    public String getNazev() {
        return "dej";
    }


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
