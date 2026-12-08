package Logika;

public class Hra {
    Inventar inventar = new Inventar();
    Lokace lokace;
    private final PrikazMluv prikazMluv = new PrikazMluv();
    private final PrikazDej prikazDej = new PrikazDej();
    private final PrikazUkol prikazUkol = new PrikazUkol();
    private final NacitaniDat nacitac = new NacitaniDat();

    public Hra() {
        System.out.println(System.getProperty("user.dir"));
        try {
            nacitac.nactiPredmety();
            nacitac.nactiUkoly();
            nacitac.nactiPostavy();
            nacitac.nactiDialogy();
            nacitac.nactiLokace();
            for (Lokace l : nacitac.getLokace()) {
                if (l.getCislo() == 1) {
                    lokace = l;
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String zpracuj(String radek) {
        try {
            if (prikazMluv.getAktivniPostava() != null) {
                if (radek.trim().matches("[0-9]+")) {
                    return prikazMluv.zpracujVolbu(
                            Integer.parseInt(radek.trim()));
                }

                prikazMluv.ukonciDialog();
            }
            String[] prikaz = radek.split(" ", 2);

            if (prikaz[0].equals("inventar")) {
                return inventar.inventar();
            } else if (prikaz[0].equals("poloz")) {
                return inventar.poloz(prikaz[1], lokace);
            } else if (prikaz[0].equals("vezmi")) {
                return inventar.vezmi(prikaz[1], lokace);
            } else if (prikaz[0].equals("prozkoumej")) {
                return inventar.prozkoumej(prikaz[1], lokace);
            } else if (prikaz[0].equals("pouzij")) {
                String[] objekty = prikaz[1].split(" ");
                return inventar.pouzij(objekty[0], objekty[1], lokace);
            } else if (prikaz[0].equals("mluv")) {
                if (prikaz.length < 2) {
                    return "S kým chceš mluvit?";
                }

                return prikazMluv.proved(prikaz[1], lokace);
            } else if (prikaz[0].equals("dej")) {
                if (prikaz.length < 2) {
                    return "Co a komu chceš dát?";
                }

                String[] argumenty = prikaz[1].trim().split("\\s+");

                if (argumenty.length != 2) {
                    return "Použij příkaz: dej predmet postava";
                }

                return prikazDej.proved(
                        argumenty[0],
                        argumenty[1],
                        inventar,
                        lokace
                );
            } else if (prikaz[0].equals("ukol")) {
                return prikazUkol.proved(nacitac.getUkoly().values());
            }
            return "Neznamy prikaz.";
        } catch (Exception e) {
            return "Neznamy prikaz.";
        }
    }
}