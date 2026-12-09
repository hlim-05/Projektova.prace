package Logika;

public class PrikazKonec implements IPrikaz {
    private final Hra hra;

    public PrikazKonec(Hra hra) {
        this.hra = hra;
    }

    @Override
    public String provedPrikaz(String... parametry) {
        hra.setKonec(true);
        return "Ukončuji hru.";
    }

    @Override
    public String getNazev() {
        return "konec";
    }
}