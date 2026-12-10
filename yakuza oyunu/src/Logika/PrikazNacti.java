package Logika;

public class PrikazNacti implements IPrikaz {
    private final Hra hra;

    public PrikazNacti(Hra hra) {
        this.hra = hra;
    }

    @Override
    public String provedPrikaz(String... parametry) {
        return hra.nactiHru();
    }

    @Override
    public String getNazev() {
        return "nacti";
    }
}
