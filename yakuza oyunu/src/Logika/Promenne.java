package Logika;

public class Promenne {
    private boolean skrinkaProzkoumana = false;
    private boolean oltarZapalen = false;
    private int pocetChybnychHesel = 0;

    public boolean getSkrinkaProzkoumana() {
        return skrinkaProzkoumana;
    }

    public boolean getOltarZapalen() {
        return oltarZapalen;
    }

    public void setSkrinkaProzkoumana(boolean hodnota) {
        skrinkaProzkoumana = hodnota;
    }

    public void setOltarZapalen(boolean hodnota) {
        oltarZapalen = hodnota;
    }

    public int getPocetChybnychHesel() {
        return pocetChybnychHesel;
    }

    public void setPocetChybnychHesel(int pocet) {
        pocetChybnychHesel = pocet;
    }

    public void zvysPocetChybnychHesel() {
        pocetChybnychHesel++;
    }
}
