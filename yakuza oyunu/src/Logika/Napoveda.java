package Logika;

public class Napoveda implements IPrikaz {

    private final HerniPlan herniPlan;

    public Napoveda(HerniPlan herniPlan) {
        this.herniPlan = herniPlan;
    }

    @Override
    public String provedPrikaz(String... parametry) {
        return proved(herniPlan.getAktualniLokace());
    }

    @Override
    public String getNazev() {
        return "napoveda";
    }


    public String proved(Lokace aktualniLokace) {
        StringBuilder sb = new StringBuilder();
        sb.append("Dostupne prikazy:\n");
        sb.append("- jdi <smer> : presun do jine lokace (sever, jih, vychod, zapad, nahoru, dolu)\n");
        sb.append("- rozhledni se : vypise popis aktualni lokace, predmety, postavy a vychody\n");
        sb.append("- vezmi <predmet> : vezme predmet z lokace do inventare\n");
        sb.append("- poloz <predmet> : polozi predmet z inventare do lokace\n");
        sb.append("- inventar : vypise predmety v inventari\n");
        sb.append("- prozkoumej <predmet> : vypise podrobny popis predmetu\n");
        sb.append("- pouzij <predmet> <cil> : pouzije predmet, napr. pouzij pecet na oltar\n");
        sb.append("- mluv <postava>, dej <predmet> <postava>, ukol, konec\n");
        sb.append("- uloz, nacti : ulozi / nacte rozehranou hru\n");
        sb.append("- napoveda : vypise tento seznam prikazu\n");
        sb.append("- heslo <4 místný kód>: zadá heslo ke dveřím\n");
        sb.append("- konec: ukončí hru bez uložení");

        if (aktualniLokace != null) {
            sb.append("\n\nCo muzes udelat tady (").append(aktualniLokace.getNazev()).append("):\n");

            if (!aktualniLokace.getSmery().isEmpty()) {
                sb.append("- můžeš zkusit jít směrem: ");
                sb.append(aktualniLokace.getSmery().stream().map(Smer::getText)
                        .collect(java.util.stream.Collectors.joining(", ")));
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
                    sb.append("- prozkoumej knihu a pokud mas klic, automaticky se ti odemknout dvere na vychod");
                    break;
                case 3:
                    sb.append("- prozkoumej denik na stole");
                    break;
                case 4:
                    sb.append("- zkus prohledat skrinku a pro cestu dolu do krypty budes potrebovat vzit pochoden");
                    break;
                case 5:
                    sb.append("- v zahrade je mnich Sato");
                    break;
                case 6:
                    sb.append("- u dveří na východ zadej čtyřmístné heslo příkazem jdi vychod <heslo> nebo heslo <4 místný kód>");
                    break;
                case 7:
                    sb.append("- vezmi pečeť ze svatého oltáře. Zpět se vrať příkazem jdi zapad <heslo>");
                    break;
                default:
                    sb.append("- rozhledni se po okoli");
                    break;
            }
        }

        return sb.toString();
    }
}
