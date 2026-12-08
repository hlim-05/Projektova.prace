package Logika;

import java.util.ArrayList;

public class Dialog {

    private final String uvodniText;
    private final ArrayList<String> moznosti;
    private final ArrayList<String> odpovedi;
    private final ArrayList<String> akce;

    public Dialog(String uvodniText) {
        this.uvodniText = uvodniText;
        this.moznosti = new ArrayList<>();
        this.odpovedi = new ArrayList<>();
        this.akce = new ArrayList<>();
    }

    public void pridejMoznost(String moznost, String odpoved, String akce) {
        moznosti.add(moznost);
        odpovedi.add(odpoved);
        this.akce.add(akce);
    }

    public String zobrazDialog() {
        String vypis = uvodniText + "\n";

        for (int i = 0; i < moznosti.size(); i++) {
            vypis += (i + 1) + ") " + moznosti.get(i) + "\n";
        }

        return vypis;
    }

    public boolean jePlatnaVolba(int volba) {
        return volba >= 1 && volba <= moznosti.size();
    }

    public String getOdpoved(int volba) {
        if (!jePlatnaVolba(volba)) {
            return zobrazDialog();
        }

        return odpovedi.get(volba - 1);
    }

    public String getAkce(int volba) {
        if (!jePlatnaVolba(volba)) {
            return "none";
        }

        return akce.get(volba - 1);
    }
}