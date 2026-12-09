package Logika;

public class Vychod {
    private final String smer;
    private final int ciloveCislo;
    private String stav;
    private final String podminka;

    public Vychod(String smer, int ciloveCislo, String stav, String podminka) {
        this.smer = smer.toLowerCase();
        this.ciloveCislo = ciloveCislo;
        this.stav = stav.toLowerCase();
        this.podminka = podminka;
    }

    public String getSmer() {
        return smer;
    }

    public int getCiloveCislo() {
        return ciloveCislo;
    }

    public String getStav() {
        return stav;
    }

    public void setStav(String stav) {
        this.stav = stav.toLowerCase();
    }

    public String getPodminka() {
        return podminka;
    }
}