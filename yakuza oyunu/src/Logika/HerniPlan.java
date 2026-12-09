package Logika;

public class HerniPlan {
    private Prostor aktualniProstor;
    private Prostor nadvori;   // start, tady se také vyhrává

    public HerniPlan() {
        zalozProstory();
    }

    private void zalozProstory() {
        nadvori = new Prostor("Popelové nádvoří", "Uprostřed stojí Ohořelý oltář.");
        Prostor archiv  = new Prostor("Archiv", "Napůl shořelé regály.");
        Prostor komnata = new Prostor("Opatova komnata", "Pokoj opata.");
        Prostor jidelna = new Prostor("Jídelna", "Na stole něco leží.");
        Prostor zahrada = new Prostor("Kamenná zahrada", "Tiché místo, kde přežil starý mnich.");
        Prostor krypta  = new Prostor("Krypta", "Tmavé, vlhké pohřebiště.");
        Prostor svatyne = new Prostor("Svatyně", "Malá posvátná místnost.");

        // volné cesty (oběma směry)
        spoj(nadvori, Smer.SEVER,  archiv,  Smer.JIH);
        spoj(nadvori, Smer.ZAPAD,  zahrada, Smer.VYCHOD);
        spoj(nadvori, Smer.VYCHOD, jidelna, Smer.ZAPAD);

        // blokované cesty: tam blokovaně, zpět volně
        archiv.setVychod(Smer.VYCHOD, new Vychod(komnata, StavVychodu.ZAMCENY, "bronzovy klic"));
        komnata.setVychod(Smer.ZAPAD, new Vychod(archiv, StavVychodu.VOLNY, null));

        jidelna.setVychod(Smer.DOLU, new Vychod(krypta, StavVychodu.TMA, "pochoden"));
        krypta.setVychod(Smer.NAHORU, new Vychod(jidelna, StavVychodu.VOLNY, null));

        krypta.setVychod(Smer.VYCHOD, new Vychod(svatyne, StavVychodu.HESLO, "1868"));
        svatyne.setVychod(Smer.ZAPAD, new Vychod(krypta, StavVychodu.VOLNY, null));

        aktualniProstor = nadvori;
    }

    private void spoj(Prostor a, Smer zA, Prostor b, Smer zB) {
        a.setVychod(zA, new Vychod(b, StavVychodu.VOLNY, null));
        b.setVychod(zB, new Vychod(a, StavVychodu.VOLNY, null));
    }

    public Prostor getAktualniProstor() { return aktualniProstor; }
    public void setAktualniProstor(Prostor p) { aktualniProstor = p; }
    public Prostor getNadvori() { return nadvori; }
}
