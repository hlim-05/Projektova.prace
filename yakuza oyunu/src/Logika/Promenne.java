package Logika;

public class Promenne {
    private boolean skrinkaProzkoumana = false;
    private boolean oltarZapalen = false;
    private int spatnePokusy = 0;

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

    public int getSpatnePokusy() {
        return spatnePokusy;
    }

    public void setSpatnePokusy(int hodnota) {
        spatnePokusy = hodnota;
    }
}
