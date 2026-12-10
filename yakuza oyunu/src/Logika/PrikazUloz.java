package Logika;

public class PrikazUloz implements IPrikaz {
    private final Hra hra;

    public PrikazUloz(Hra hra) {
        this.hra = hra;
    }

    @Override
    public String provedPrikaz(String... parametry) {
        return hra.ulozHru();
    }

    @Override
    public String getNazev() {
        return "uloz";
    }
}
