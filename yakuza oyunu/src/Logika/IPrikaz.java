package Logika;

public interface IPrikaz {

    // Provede příkaz a vrátí text, který se vypíše hráči.
    String provedPrikaz(String... parametry);

    // Slovo, kterým hráč příkaz vyvolá (malými písmeny, bez diakritiky).
    String getNazev();
}