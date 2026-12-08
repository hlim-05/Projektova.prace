
package Testy;

import Logika.Inventar;
import Logika.Lokace;
import Logika.Predmet;
import Logika.Promenne;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class InventarTest {

    private Inventar inventar;
    private Lokace lokace;

    @BeforeEach
    void nastaveni() {
        inventar = new Inventar(new Promenne());
        lokace = new Lokace(1, "Nádvoří", "Popis nádvoří.");

        Predmet klic = new Predmet(
                new ArrayList<>(Arrays.asList("klic", "klíč")),
                "Bronzový klíč",
                true,
                "dvere",
                true,
                "Starý bronzový klíč."
        );

        Predmet dvere = new Predmet(
                new ArrayList<>(Arrays.asList("dvere", "dveře")),
                "Kamenné dveře",
                false,
                "nic",
                false,
                "Dveře blokují cestu."
        );

        Predmet skrinka = new Predmet(
                new ArrayList<>(Arrays.asList("skrinka", "skříňka")),
                "Skříňka",
                false,
                "nic",
                false,
                "Stará skříňka."
        );

        lokace.pridejPredmet(klic);
        lokace.pridejPredmet(dvere);
        lokace.pridejPredmet(skrinka);
    }

    @Test
    void vezmiPredmet() {
        String vysledek = inventar.vezmi("klic", lokace);

        assertEquals("Vzal jsi Bronzový klíč.", vysledek);
        assertEquals("Inventar obsahuje: Bronzový klíč", inventar.inventar());
        assertEquals(2, lokace.getPredmety().size());
    }

    @Test
    void nelzeVzítNepohyblivyPredmet() {
        String vysledek = inventar.vezmi("skrinka", lokace);

        assertEquals("To nelze vzít.", vysledek);
        assertEquals("Nemáš u sebe nic.", inventar.inventar());
    }

    @Test
    void vezmiNeexistujiciPredmet() {
        String vysledek = inventar.vezmi("pochoden", lokace);

        assertEquals("Nic takového tu není.", vysledek);
    }

    @Test
    void polozPredmet() {
        inventar.vezmi("klic", lokace);

        String vysledek = inventar.poloz("klic", lokace);

        assertEquals("Položil jsi Bronzový klíč na zem.", vysledek);
        assertEquals("Nemáš u sebe nic.", inventar.inventar());
        assertEquals(3, lokace.getPredmety().size());
    }

    @Test
    void polozPredmetKteryNemam() {
        String vysledek = inventar.poloz("klic", lokace);

        assertEquals("Tento předmět nemáš.", vysledek);
    }

    @Test
    void prozkoumejPredmetVLokaci() {
        String vysledek = inventar.prozkoumej("klic", lokace);

        assertEquals("Starý bronzový klíč.", vysledek);
    }

    @Test
    void prozkoumejPredmetVInventari() {
        inventar.vezmi("klic", lokace);

        String vysledek = inventar.prozkoumej("klic", lokace);

        assertEquals("Starý bronzový klíč.", vysledek);
    }

    @Test
    void pouzijPredmetNaNevhodnyCil() {
        inventar.vezmi("klic", lokace);

        String vysledek = inventar.pouzij("klic", "skrinka", lokace);

        assertEquals("Toto na sebe nelze použít.", vysledek);
        assertEquals("Inventar obsahuje: Bronzový klíč", inventar.inventar());
    }

    @Test
    void pouzijPredmetKteryNemam() {
        String vysledek = inventar.pouzij("klic", "dvere", lokace);

        assertEquals("Tento předmět nemáš.", vysledek);
    }

    @Test
    void prozkoumejSkrinku() {
        Promenne promenne = new Promenne();
        Inventar inventar = new Inventar(promenne);

        Lokace mistnost = new Lokace(1, "Jídelna", "Popis.");

        Predmet skrinka = new Predmet(
                new ArrayList<>(Arrays.asList("skrinka")),
                "Skříňka", false, "nic", false, "Stará skříňka."
        );

        Predmet pochoden = new Predmet(
                new ArrayList<>(Arrays.asList("pochoden")),
                "Pochodeň", true, "nic", false, "Stará pochodeň."
        );

        mistnost.pridejPredmet(skrinka);
        mistnost.pridejSkrytePredmety(pochoden);

        String vysledek = inventar.prozkoumej("skrinka", mistnost);

        assertEquals(
                "Otevřel jsi skříňku. Uvnitř jsi našel Pochodeň.",
                vysledek
        );

        assertTrue(promenne.getSkrinkaProzkoumana());
        assertTrue(mistnost.getPredmety().contains(pochoden));
        assertFalse(mistnost.getSkrytePredmety().contains(pochoden));
    }

    @Test
    void zapalPochoden() {
        Promenne promenne = new Promenne();
        Inventar inventar = new Inventar(promenne);

        Lokace mistnost = new Lokace(1, "Jídelna", "Popis.");

        Predmet pochoden = new Predmet(
                new ArrayList<>(Arrays.asList("pochoden")),
                "Pochodeň", true, "nic", false, "Stará pochodeň."
        );

        mistnost.pridejPredmet(pochoden);
        inventar.vezmi("pochoden", mistnost);

        String vysledek = inventar.pouzij("pochoden", null, mistnost);

        assertEquals("Zapálil jsi pochodeň.", vysledek);
        assertTrue(promenne.getPochodenZapalena());
    }

    @Test
    void zapalJizZapalenouPochoden() {
        Promenne promenne = new Promenne();
        Inventar inventar = new Inventar(promenne);

        Lokace mistnost = new Lokace(1, "Jídelna", "Popis.");

        Predmet pochoden = new Predmet(
                new ArrayList<>(Arrays.asList("pochoden")),
                "Pochodeň", true, "nic", false, "Stará pochodeň."
        );

        mistnost.pridejPredmet(pochoden);
        inventar.vezmi("pochoden", mistnost);

        inventar.pouzij("pochoden", null, mistnost);

        String vysledek = inventar.pouzij("pochoden", null, mistnost);

        assertEquals("Pochodeň už hoří.", vysledek);
        assertTrue(promenne.getPochodenZapalena());
    }

    @Test
    void pouzijPecetNaOltar() {
        Promenne promenne = new Promenne();
        Inventar inventar = new Inventar(promenne);

        Lokace mistnost = new Lokace(1, "Nádvoří", "Popis.");

        Predmet pecet = new Predmet(
                new ArrayList<>(Arrays.asList("pecet")),
                "Pečeť svatého plamene",
                true, "oltar", false, "Pečeť."
        );

        Predmet oltar = new Predmet(
                new ArrayList<>(Arrays.asList("oltar")),
                "Oltář",
                false, "nic", false, "Oltář."
        );

        mistnost.pridejPredmet(pecet);
        mistnost.pridejPredmet(oltar);
        inventar.vezmi("pecet", mistnost);

        String vysledek = inventar.pouzij("pecet", "oltar", mistnost);

        assertEquals("Zažehl jsi plamen na oltáři.", vysledek);
        assertTrue(promenne.getOltarZapalen());
        assertEquals(
                "Inventar obsahuje: Pečeť svatého plamene",
                inventar.inventar()
        );
    }
}
