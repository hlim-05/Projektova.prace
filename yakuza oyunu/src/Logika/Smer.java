package Logika;

public enum Smer {
    SEVER("sever"), JIH("jih"), VYCHOD("východ"), ZAPAD("západ"), DOLU("dolů"), NAHORU("nahoru");

    private final String text;

    Smer(String text) { this.text = text; }

    public String getText() { return text; }

    // Převede text od hráče (už bez diakritiky) na směr. Neznámý text vrátí null.
    public static Smer zTextu(String zadano) {
        for (Smer smer : values()) {
            if (smer.name().toLowerCase().equals(zadano)) {
                return smer;
            }
        }
        return null;
    }
}