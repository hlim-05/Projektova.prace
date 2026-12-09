package Logika;

public class Napoveda {

    public String proved(Lokace aktualniLokace) {
        StringBuilder sb = new StringBuilder();
        sb.append("Dostupne prikazy:\n");
        sb.append("- jdi <smer> : presun do jine lokace (sever, jih, vychod, zapad, nahoru, dolu)\n");
        sb.append("- rozhledni se : vypise popis aktualni lokace, predmety, postavy a vychody\n");
        sb.append("- vezmi <predmet> : vezme predmet z lokace do inventare\n");
        sb.append("- poloz <predmet> : polozi predmet z inventare do lokace\n");
        sb.append("- inventar : vypise predmety v inventari\n");
        sb.append("- prozkoumej <predmet> : vypise podrobny popis predmetu\n");
        sb.append("- pouzij <predmet> [na <objekt>] : pouzije predmet, napr. pouzij pochoden nebo pouzij pecet oltar\n");
        sb.append("- napoveda : vypise tento seznam prikazu");

        if (aktualniLokace != null) {
            sb.append("\n\nCo muzes udelat tady (").append(aktualniLokace.getNazev()).append("):\n");

            if (aktualniLokace.getVychody() != null && !aktualniLokace.getVychody().isEmpty()) {
                sb.append("- muzes zkusit jit smerem: ");
                for (int i = 0; i < aktualniLokace.getVychody().size(); i++) {
                    sb.append(aktualniLokace.getVychody().get(i).getSmer());
                    if (i < aktualniLokace.getVychody().size() - 1) {
                        sb.append(", ");
                    }
                }
                sb.append("\n");
            }

            if (aktualniLokace.getPredmety() != null && !aktualniLokace.getPredmety().isEmpty()) {
                sb.append("- predmety v mistnosti (muzete je prozkoumat nebo vzit): ");
                for (int i = 0; i < aktualniLokace.getPredmety().size(); i++) {
                    sb.append(aktualniLokace.getPredmety().get(i).getKlicoveSlovo());
                    if (i < aktualniLokace.getPredmety().size() - 1) {
                        sb.append(", ");
                    }
                }
                sb.append("\n");
            }

            switch (aktualniLokace.getCislo()) {
                case 1:
                    sb.append("- az budes mit pecet, muzes ji pouzit na oltar (pouzij pecet oltar)");
                    break;
                case 2:
                    sb.append("- prozkoumej knihu a pokud mas klic, zkus odemknout dvere na vychod");
                    break;
                case 3:
                    sb.append("- prozkoumej denik na stole");
                    break;
                case 4:
                    sb.append("- zkus prohledat skrinku a pro cestu dolu do krypty budes potrebovat pochoden");
                    break;
                case 5:
                    sb.append("- v zahrade je mnich Sato (az doplnis dialogy a ukoly)");
                    break;
                case 6:
                    sb.append("- u dveri na vychod se zadava ctyrmistne heslo");
                    break;
                case 7:
                    sb.append("- vezmi pecet ze svateho oltare");
                    break;
                default:
                    sb.append("- rozhledni se po okoli");
                    break;
            }
        }

        return sb.toString();
    }
}
