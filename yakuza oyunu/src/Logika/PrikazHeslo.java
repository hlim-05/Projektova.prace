package Logika;

public class PrikazHeslo implements IPrikaz{
    private final HerniPlan herniPlan;

    public PrikazHeslo(HerniPlan herniPlan) {
        this.herniPlan = herniPlan;
    }

    @Override
    public String getNazev() {
        return "heslo";
    }

    @Override
    public String provedPrikaz(String... parametry) {
        if (herniPlan.getAktualniLokace().getCislo() != 6) {
            return "Tady žádné heslo zadávat nemusíš.";
        }
        if (parametry.length == 0) {
            return "Jaké heslo?";
        }
        if (!parametry[0].equals("1868")) {
            Promenne promenne = herniPlan.getPromenne();
            promenne.setSpatnePokusy(promenne.getSpatnePokusy() + 1);
            if (promenne.getSpatnePokusy() >= 3) {
                herniPlan.setProhra(true);
                return "Zadal jsi třikrát špatné heslo. Dveře se navždy zapečetily.";
            }
            return "Nesprávné heslo.";
        }

        Vychod vychod = herniPlan.getAktualniLokace().getVychod(Smer.VYCHOD);
        if (vychod == null) {
            return "Žádné dveře tímto směrem tu nejsou.";
        }

        if (vychod.getStav() == StavVychodu.VOLNY) {
            return "Dveře do Svatyně už jsou odemčené.";
        }
        vychod.setStav(StavVychodu.VOLNY);
        Vychod opacnyVychod = vychod.getCil().getVychod(Smer.ZAPAD);
        opacnyVychod.setStav(StavVychodu.VOLNY);
        return "Heslo je správné. Dveře do Svatyně se otevřely.";
    }
}
