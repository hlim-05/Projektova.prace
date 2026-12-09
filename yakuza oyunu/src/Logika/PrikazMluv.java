package Logika;

public class PrikazMluv implements IPrikaz {

    private final HerniPlan herniPlan;

    public PrikazMluv(HerniPlan herniPlan) {
        this.herniPlan = herniPlan;
    }

    public PrikazMluv() {
        this(null);
    }

    @Override
    public String provedPrikaz(String... parametry) {
        return proved(String.join(" ", parametry), herniPlan.getAktualniLokace());
    }

    @Override
    public String getNazev() {
        return "mluv";
    }


    private Postava aktivniPostava;

    public String proved(String jmeno, Lokace lokace) {
        if (jmeno == null || jmeno.isBlank()) {
            return "S kým chceš mluvit?";
        }

        Postava postava = lokace.najdiPostavu(jmeno);

        if (postava == null) {
            return "Tady s nikým takovým mluvit nemůžeš.";
        }

        Dialog dialog = postava.getDialog(
                postava.getUkol().getStav()
        );

        if (dialog == null) {
            return "Tato postava s tebou nemá o čem mluvit.";
        }

        aktivniPostava = postava;

        return dialog.zobrazDialog();
    }

    public Postava getAktivniPostava() {
        return aktivniPostava;
    }

    public void ukonciDialog() {
        aktivniPostava = null;
    }
    public String zpracujVolbu(int volba) {
        if (aktivniPostava == null) {
            return "Právě s nikým nemluvíš.";
        }

        Ukol ukol = aktivniPostava.getUkol();
        Dialog dialog = aktivniPostava.getDialog(ukol.getStav());

        if (!dialog.jePlatnaVolba(volba)) {
            return "Neplatná volba.\n" + dialog.zobrazDialog();
        }

        String odpoved = dialog.getOdpoved(volba);
        String akce = dialog.getAkce(volba);

        if (akce.equals("zahaj")) {
            ukol.zahaj();
            ukonciDialog();
            return odpoved + " (Úkol zahájen)";
        }

        if (akce.equals("konec")) {
            ukonciDialog();
            return odpoved;
        }

        return odpoved + "\n" + dialog.zobrazDialog();
    }
}