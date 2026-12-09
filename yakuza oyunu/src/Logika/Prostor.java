package Logika;

public class Prostor {
    private final String nazev;
    private final String popis;
    private final Map<Smer, Vychod> vychody = new EnumMap<>(Smer.class);

    public Prostor(String nazev, String popis) { this.nazev = nazev; this.popis = popis; }

    public void setVychod(Smer smer, Vychod vychod) { vychody.put(smer, vychod); }
    public Vychod getVychod(Smer smer) { return vychody.get(smer); }
    public String getNazev() { return nazev; }

    public String dlouhyPopis() {
        return nazev.toUpperCase() + "\n" + popis + "\nVýchody: " + vychody.keySet();
    }
}
