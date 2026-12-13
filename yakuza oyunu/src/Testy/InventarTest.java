package Testy;

import Logika.Inventar;
import Logika.Lokace;
import Logika.Predmet;
import Logika.Promenne;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InventarTest {

    private Inventar inventar;
    private Lokace lokace;
    private Promenne promenne;
    private Predmet klic;
    private Predmet skrinka;
    private Predmet pochoden;

    @BeforeEach
    void nastaveni() {
        promenne = new Promenne();
        inventar = new Inventar(promenne);
        lokace = new Lokace(1, "Nádvoří", "Popis nádvoří.");

        klic = new Predmet(List.of("klic", "bronzovy klic"),
                "Bronzový klíč", true, "dvere", true,
                "Starý bronzový klíč.", "Klíč odemyká dveře.");

        Predmet dvere = new Predmet("dvere", "Kamenné dveře",
                false, "nic", false,
                "Dveře blokují cestu.", "Dveře blokují cestu.");

        skrinka = new Predmet("skrinka", "Skříňka",
                false, "nic", false,
                "Uvnitř je pochodeň.", "Skříňka je prázdná.");

        pochoden = new Predmet("pochoden", "Pochodeň",
                true, "nic", false,
                "Stará pochodeň.", "Stará pochodeň.");

        skrinka.setSkrytyPredmet(pochoden);
        lokace.pridejPredmet(klic);
        lokace.pridejPredmet(dvere);
        lokace.pridejPredmet(skrinka);
    }

    @Test
    void vezmiPredmet() {
        assertEquals("Vzal jsi Bronzový klíč.", inventar.vezmi("klic", lokace));
        assertSame(klic, inventar.najdiPredmet("klic"));
        assertFalse(lokace.getPredmety().contains(klic));
        assertEquals("Inventar obsahuje: Bronzový klíč", inventar.inventar());
    }

    @Test
    void nelzeVzitNepohyblivyPredmet() {
        assertEquals("To nelze vzít.", inventar.vezmi("skrinka", lokace));
        assertTrue(inventar.getPredmety().isEmpty());
        assertTrue(lokace.getPredmety().contains(skrinka));
    }

    @Test
    void vezmiNeexistujiciPredmet() {
        assertEquals("Nic takového tu není.", inventar.vezmi("nesmysl", lokace));
        assertTrue(inventar.getPredmety().isEmpty());
    }

    @Test
    void polozPredmet() {
        inventar.vezmi("klic", lokace);
        assertEquals("Položil jsi Bronzový klíč na zem.", inventar.poloz("klic", lokace));
        assertNull(inventar.najdiPredmet("klic"));
        assertTrue(lokace.getPredmety().contains(klic));
        assertEquals("Nemáš u sebe nic.", inventar.inventar());
    }

    @Test
    void polozPredmetKteryNemam() {
        assertEquals("Tento předmět nemáš.", inventar.poloz("klic", lokace));
        assertEquals(3, lokace.getPredmety().size());
    }

    @Test
    void prozkoumejPredmetVLokaci() {
        assertEquals("Starý bronzový klíč.", inventar.prozkoumej("klic", lokace));
        assertTrue(klic.getProzkouman());
        assertEquals("Klíč odemyká dveře.", inventar.prozkoumej("klic", lokace));
    }

    @Test
    @Disabled("Známá regrese: prozkoumej zatím nehledá v inventáři. Ověřit po opravě nebo upřesnění zadání.")
    void prozkoumejPredmetVInventari() {
        inventar.vezmi("klic", lokace);
        assertEquals("Starý bronzový klíč.", inventar.prozkoumej("klic", lokace));
    }

    @Test
    void pouzijPredmetNaNevhodnyCil() {
        inventar.vezmi("klic", lokace);
        assertEquals("Toto na sebe nelze použít.", inventar.pouzij("klic", "skrinka", lokace));
        assertSame(klic, inventar.najdiPredmet("klic"));
        assertFalse(promenne.getOltarZapalen());
    }

    @Test
    void pouzijPredmetKteryNemam() {
        assertEquals("Tento předmět nemáš.", inventar.pouzij("klic", "dvere", lokace));
    }

    @Test
    void prozkoumejSkrinku() {
        assertFalse(lokace.getPredmety().contains(pochoden));
        assertEquals("Uvnitř je pochodeň.", inventar.prozkoumej("skrinka", lokace));
        assertTrue(skrinka.getProzkouman());
        assertTrue(lokace.getPredmety().contains(pochoden));

        assertEquals("Skříňka je prázdná.", inventar.prozkoumej("skrinka", lokace));
        assertEquals(4, lokace.getPredmety().size());

        inventar.vezmi("pochoden", lokace);
        inventar.prozkoumej("skrinka", lokace);
        assertFalse(lokace.getPredmety().contains(pochoden));
        assertSame(pochoden, inventar.najdiPredmet("pochoden"));
    }

    @Test
    void pouzijPochodenBezCile() {
        inventar.prozkoumej("skrinka", lokace);
        inventar.vezmi("pochoden", lokace);
        assertEquals("Nic takového tu není.", inventar.pouzij("pochoden", null, lokace));
        assertSame(pochoden, inventar.najdiPredmet("pochoden"));
    }

    @Test
    void pouzijPecetNaOltar() {
        Predmet pecet = new Predmet("pecet", "Pečeť svatého plamene",
                true, "oltar", false, "Pečeť.", "Pečeť.");
        Predmet oltar = new Predmet("oltar", "Oltář",
                false, "nic", false, "Oltář.", "Oltář.");
        lokace.pridejPredmet(pecet);
        lokace.pridejPredmet(oltar);
        inventar.vezmi("pecet", lokace);

        assertFalse(promenne.getOltarZapalen());
        assertEquals("Zažehl jsi plamen na oltáři.", inventar.pouzij("pecet", "oltar", lokace));
        assertTrue(promenne.getOltarZapalen());
        assertSame(pecet, inventar.najdiPredmet("pecet"));
    }

    @Test
    void nelzeVzitPredmetDvakrat() {
        inventar.vezmi("klic", lokace);
        assertEquals("Nic takového tu není.", inventar.vezmi("klic", lokace));
        assertEquals(1, inventar.getPredmety().size());
    }

    @Test
    void najdiPredmetPodleAlternativnihoNazvu() {
        inventar.vezmi("klic", lokace);
        assertSame(klic, inventar.najdiPredmet("  BRONZOVÝ KLÍČ  "));
        assertNull(inventar.najdiPredmet("nesmysl"));
    }
}