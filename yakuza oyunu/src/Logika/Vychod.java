package Logika;

public class Vychod {
    private final Lokace cil;
    private StavVychodu stav;
    private final String podminka;

    public Vychod(Lokace cil, StavVychodu stav, String podminka) {
        this.cil = cil; this.stav = stav; this.podminka = podminka;
    }
    public Lokace getCil() { return cil; }
    public StavVychodu getStav() { return stav; }
    public void setStav(StavVychodu stav) { this.stav = stav; }
    public String getPodminka() { return podminka; }
}
