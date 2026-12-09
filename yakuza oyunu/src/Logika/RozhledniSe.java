package Logika;

public class RozhledniSe {

    public String proved(Lokace aktualniLokace) {
        StringBuilder sb = new StringBuilder();
        sb.append(aktualniLokace.getNazev()).append("\n");
        sb.append(aktualniLokace.getPopis());

        // Predmety v lokaci
        sb.append("\nPredmety: ");
        if (aktualniLokace.getPredmety() == null || aktualniLokace.getPredmety().isEmpty()) {
            sb.append("zadne");
        } else {
            for (int i = 0; i < aktualniLokace.getPredmety().size(); i++) {
                sb.append(aktualniLokace.getPredmety().get(i).getNazev());
                if (i < aktualniLokace.getPredmety().size() - 1) {
                    sb.append(", ");
                }
            }
        }

        // Postavy (zatim pripravene, nez doplnis NPC)
        sb.append("\nPostavy: nikdo tu neni");

        // Vychody z lokace
        sb.append("\nVychody: ");
        if (aktualniLokace.getVychody() == null || aktualniLokace.getVychody().isEmpty()) {
            sb.append("zadne");
        } else {
            for (int i = 0; i < aktualniLokace.getVychody().size(); i++) {
                sb.append(aktualniLokace.getVychody().get(i).getSmer());
                if (i < aktualniLokace.getVychody().size() - 1) {
                    sb.append(", ");
                }
            }
        }

        return sb.toString();
    }
}