package Testy;

import Logika.HerniPlan;
import Logika.Lokace;
import Logika.Napoveda;
import Logika.Predmet;
import Logika.Smer;
import Logika.StavVychodu;
import Logika.Vychod;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NapovedaTest {

    // Metoda proved pracuje pouze s předanou lokací.
    private final Napoveda napoveda = new Napoveda(null);

    @Test
    void obecnaNapovedaBezLokace() {
        String text = napoveda.proved(null);

        assertTrue(text.contains("Dostupne prikazy:"));
        assertTrue(text.contains("jdi <smer>"));
        assertTrue(text.contains("vezmi <predmet>"));
        assertTrue(text.contains("inventar"));
        assertTrue(text.contains("uloz, nacti"));
        assertFalse(text.contains("Co muzes udelat tady"));
    }

    @Test
    void napovedaPrazdneLokace() {
        Lokace lokace = new Lokace(99, "Prázdná místnost", "Popis.");
        String text = napoveda.proved(lokace);

        assertTrue(text.contains("Co muzes udelat tady (Prázdná místnost):"));
        assertFalse(text.contains("můžeš zkusit jít směrem:"));
        assertFalse(text.contains("predmety v mistnosti"));
        assertTrue(text.contains("rozhledni se po okoli"));
    }

    @Test
    void napovedaZobrazujeDostupneSmery() {
        Lokace lokace = new Lokace(99, "Místnost", "Popis.");
        Lokace cil = new Lokace(100, "Chodba", "Popis.");
        lokace.setVychod(Smer.SEVER, new Vychod(cil, StavVychodu.VOLNY, ""));
        lokace.setVychod(Smer.VYCHOD, new Vychod(cil, StavVychodu.VOLNY, ""));

        String text = napoveda.proved(lokace);

        assertTrue(text.contains("můžeš zkusit jít směrem: sever, východ\n"));
    }

    @Test
    void napovedaZobrazujePredmetyPodKlicovymiSlovy() {
        Lokace lokace = new Lokace(99, "Místnost", "Popis.");
        lokace.pridejPredmet(new Predmet("klic", "Bronzový klíč", true,
                "dvere", false, "Klíč.", "Klíč."));
        lokace.pridejPredmet(new Predmet("kniha", "Chrámová kniha", true,
                "nic", false, "Kniha.", "Kniha."));

        String text = napoveda.proved(lokace);

        assertTrue(text.contains("predmety v mistnosti"));
        assertTrue(text.contains(": klic, kniha\n"));
        assertFalse(text.contains(": klic, kniha,\n"));
    }

    @Test
    void napovedaObsahujeMistniRadyProVsechnyLokace() {
        String[] rady = {
                "pouzij pecet oltar",
                "odemknout dvere",
                "prozkoumej denik",
                "pochoden",
                "mnich Sato",
                "jdi vychod <heslo>",
                "jdi zapad <heslo>"
        };
        for (int i = 0; i < rady.length; i++) {
            Lokace lokace = new Lokace(i + 1, "Lokace " + (i + 1), "Popis.");
            assertTrue(napoveda.proved(lokace).contains(rady[i]),
                    "Chybí místní rada pro lokaci " + (i + 1));
        }
    }

    @Test
    void prikazPouzivaAktualniLokaci() {
        HerniPlan plan = new HerniPlan();
        Napoveda prikaz = new Napoveda(plan);
        plan.setAktualniLokace(new Lokace(99, "Testovací lokace", "Popis."));

        assertEquals("napoveda", prikaz.getNazev());
        assertTrue(prikaz.provedPrikaz().contains("Co muzes udelat tady (Testovací lokace):"));
    }
}
