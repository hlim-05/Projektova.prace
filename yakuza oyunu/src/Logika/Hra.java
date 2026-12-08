package Logika;

public class Hra {
    Promenne promenne = new Promenne();
    Inventar inventar = new Inventar(promenne);
    Lokace lokace;

    public Hra(){
        System.out.println(System.getProperty("user.dir"));
        NacitaniDat nacitac = new NacitaniDat();
        try {
            nacitac.nactiPredmety();
            nacitac.nactiLokace();
            for (Lokace l : nacitac.getLokace()) {
                if (l.getCislo() == 1) {
                    lokace = l;
                    break;
                }
            }
        } catch (Exception e) {
            System.out.println("Chyba při načítání souborů.");
        }
    }

    public String zpracuj(String radek) {
        try {
            String[] prikaz = radek.split(" ",2);

            if (prikaz[0].equals("inventar")) {
                return inventar.inventar();
            }
            else if (prikaz[0].equals("poloz")) {
                return inventar.poloz(prikaz[1], lokace);
            }
            else if (prikaz[0].equals("vezmi")) {
                return inventar.vezmi(prikaz[1], lokace);
            }
            else if (prikaz[0].equals("prozkoumej")) {
                return inventar.prozkoumej(prikaz[1], lokace);
            }
            else if (prikaz[0].equals("pouzij")) {
                String[] objekty = prikaz[1].split(" ", 2);
                if (objekty.length == 1) {
                    return inventar.pouzij(objekty[0], null, lokace);
                }
                return inventar.pouzij(objekty[0], objekty[1], lokace);
            }
            return "Neznamy prikaz.";
        } catch (Exception e) {
            return "Neznamy prikaz.";
        }
    }
}