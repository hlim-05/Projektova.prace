package Logika;

public class Hra {
    Inventar inventar = new Inventar();
    public String zpracuj(String radek) {
        try {
            String[] prikaz = radek.split(" ");

            if (prikaz[0].equals("inventar")) {
                return inventar.obsahuje();
            }
            else if (prikaz[0].equals("poloz")) {
                return inventar.poloz(prikaz[1]);
            }
            else if (prikaz[0].equals("vezmi")) {
                inventar.vezmi(prikaz[1]);
                return "Vzal jsi: " + prikaz[1];
            }
            return "Neznamy prikaz.";
        } catch (Exception e) {
            return "Neznamy prikaz.";
        }
    }
}