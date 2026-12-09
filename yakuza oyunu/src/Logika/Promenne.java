package Logika;

public class Promenne {
    private boolean skrinkaProzkoumana = false;
    private boolean pochodenZapalena = false;
    private boolean oltarZapalen = false;

    public boolean getSkrinkaProzkoumana() {
        return skrinkaProzkoumana;
    }

    public boolean getPochodenZapalena() {
        return pochodenZapalena;
    }

    public boolean getOltarZapalen() {
        return oltarZapalen;
    }

    public void setSkrinkaProzkoumana(boolean hodnota) {
        skrinkaProzkoumana = hodnota;
    }

    public void setPochodenZapalena(boolean hodnota) {
        pochodenZapalena = hodnota;
    }

    public void setOltarZapalen(boolean hodnota) {
        oltarZapalen = hodnota;
    }
}
