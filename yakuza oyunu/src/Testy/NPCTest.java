package Testy;

import Logika.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class NPCTest {

    @Test
    void testSplneniUkolu() {
        Predmet koule = new Predmet(
                "koule", "Rýžová koule",
                true, "sato", true, "Jídlo pro mnicha.", "Jídlo pro mnicha."
        );

        Predmet klic = new Predmet(
                "klic", "Bronzový klíč",
                true, "dvere", true, "Starý klíč.", "Starý klíč."
        );

        Ukol ukol = new Ukol(
                "Přines Satovi rýžovou kouli",
                "koule", klic
        );

        Postava sato = new Postava(
                "sato", "Starý mnich Sato",
                "Hladový mnich.", ukol
        );

        Lokace zahrada = new Lokace(
                5, "Kamenná zahrada", "Zahrada chrámu."
        );

        zahrada.pridejPostavu(sato);

        Inventar inventar = new Inventar();
        inventar.pridejPredmet(koule);

        ukol.zahaj();

        PrikazDej prikaz = new PrikazDej();
        String vysledek = prikaz.proved(
                "koule", "sato", inventar, zahrada
        );

        assertEquals(StavUkolu.SPLNEN, ukol.getStav());
        assertNull(inventar.najdiPredmet("koule"));
        assertSame(klic, inventar.najdiPredmet("klic"));
        assertTrue(vysledek.contains("Úkol splněn!"));
    }

    @Test
    void testChybejiciPredmet() {
        Predmet klic = new Predmet(
                "klic", "Bronzový klíč",
                true, "dvere", true, "Starý klíč.", "Starý klíč."
        );

        Ukol ukol = new Ukol(
                "Přines Satovi rýžovou kouli",
                "koule", klic
        );

        Postava sato = new Postava(
                "sato", "Starý mnich Sato",
                "Hladový mnich.", ukol
        );

        Lokace zahrada = new Lokace(
                5, "Kamenná zahrada", "Zahrada chrámu."
        );

        zahrada.pridejPostavu(sato);

        Inventar inventar = new Inventar();
        ukol.zahaj();

        PrikazDej prikaz = new PrikazDej();

        String vysledek = prikaz.proved(
                "koule", "sato", inventar, zahrada
        );

        assertEquals("Tento předmět nemáš.", vysledek);
        assertEquals(StavUkolu.ZAHAJEN, ukol.getStav());
        assertNull(inventar.najdiPredmet("klic"));
    }

    @Test
    void testNepritomnaPostava() {
        Lokace nadvori = new Lokace(
                1, "Popelové nádvoří", "Vyhořelý chrám."
        );

        Inventar inventar = new Inventar();

        Predmet koule = new Predmet(
                "koule", "Rýžová koule",
                true, "sato", true, "Jídlo pro mnicha.", "Jídlo pro mnicha."
        );

        inventar.pridejPredmet(koule);

        PrikazDej prikaz = new PrikazDej();

        String vysledek = prikaz.proved(
                "koule", "sato", inventar, nadvori
        );

        assertEquals("Taková postava tu není.", vysledek);
        assertSame(koule, inventar.najdiPredmet("koule"));
        assertNull(inventar.najdiPredmet("klic"));
    }

    @Test
    void testNespravnyPredmet() {
        Predmet klic = new Predmet(
                "klic", "Bronzový klíč",
                true, "dvere", true, "Starý klíč.", "Starý klíč."
        );

        Predmet kniha = new Predmet(
                "kniha", "Chrámová kniha",
                true, "nic", false, "Stará kniha.", "Stará kniha."
        );

        Ukol ukol = new Ukol(
                "Přines Satovi rýžovou kouli",
                "koule", klic
        );

        Postava sato = new Postava(
                "sato", "Starý mnich Sato",
                "Hladový mnich.", ukol
        );

        Lokace zahrada = new Lokace(
                5, "Kamenná zahrada", "Zahrada chrámu."
        );

        zahrada.pridejPostavu(sato);

        Inventar inventar = new Inventar();
        inventar.pridejPredmet(kniha);

        ukol.zahaj();

        PrikazDej prikaz = new PrikazDej();

        String vysledek = prikaz.proved(
                "kniha", "sato", inventar, zahrada
        );

        assertEquals("Tento předmět postava nepotřebuje.", vysledek);
        assertSame(kniha, inventar.najdiPredmet("kniha"));
        assertNull(inventar.najdiPredmet("klic"));
        assertEquals(StavUkolu.ZAHAJEN, ukol.getStav());
    }

    @Test
    void testOpakovaneSplneniUkolu() {
        Predmet koule = new Predmet(
                "koule", "Rýžová koule",
                true, "sato", true, "Jídlo pro mnicha.", "Jídlo pro mnicha."
        );

        Predmet klic = new Predmet(
                "klic", "Bronzový klíč",
                true, "dvere", true, "Starý klíč.", "Starý klíč."
        );

        Ukol ukol = new Ukol(
                "Přines Satovi rýžovou kouli",
                "koule", klic
        );

        Postava sato = new Postava(
                "sato", "Starý mnich Sato",
                "Hladový mnich.", ukol
        );

        Lokace zahrada = new Lokace(
                5, "Kamenná zahrada", "Zahrada chrámu."
        );

        zahrada.pridejPostavu(sato);

        Inventar inventar = new Inventar();
        inventar.pridejPredmet(koule);

        ukol.zahaj();

        PrikazDej prikaz = new PrikazDej();

        prikaz.proved("koule", "sato", inventar, zahrada);

        inventar.pridejPredmet(koule);

        String vysledek = prikaz.proved(
                "koule", "sato", inventar, zahrada
        );

        assertEquals("Tento úkol už jsi splnil.", vysledek);
        assertEquals(StavUkolu.SPLNEN, ukol.getStav());
        assertSame(koule, inventar.najdiPredmet("koule"));

        assertTrue(inventar.odeberPredmet(klic));
        assertNull(inventar.najdiPredmet("klic"));
    }

    @Test
    void testZobrazeniDialogu() {
        Predmet klic = new Predmet(
                "klic", "Bronzový klíč",
                true, "dvere", true, "Starý klíč.", "Starý klíč."
        );

        Ukol ukol = new Ukol(
                "Přines Satovi rýžovou kouli",
                "koule", klic
        );

        Postava sato = new Postava(
                "sato", "Starý mnich Sato",
                "Hladový mnich.", ukol
        );

        Dialog dialog = new Dialog("Jsem hladový.");

        dialog.pridejMoznost(
                "Máš nějaký klíč?",
                "Přines mi rýžovou kouli.",
                "zahaj"
        );

        sato.pridejDialog(StavUkolu.NEZAHAJEN, dialog);

        Lokace zahrada = new Lokace(
                5, "Kamenná zahrada", "Zahrada chrámu."
        );

        zahrada.pridejPostavu(sato);

        PrikazMluv prikaz = new PrikazMluv();

        String vysledek = prikaz.proved("sato", zahrada);

        assertTrue(vysledek.contains("Jsem hladový."));
        assertTrue(vysledek.contains("1) Máš nějaký klíč?"));
        assertSame(sato, prikaz.getAktivniPostava());
        assertEquals(StavUkolu.NEZAHAJEN, ukol.getStav());
    }

    @Test
    void testZahajeniUkoluDialogem() {
        Predmet klic = new Predmet(
                "klic", "Bronzový klíč",
                true, "dvere", true, "Starý klíč.", "Starý klíč."
        );

        Ukol ukol = new Ukol(
                "Přines Satovi rýžovou kouli",
                "koule", klic
        );

        Postava sato = new Postava(
                "sato", "Starý mnich Sato",
                "Hladový mnich.", ukol
        );

        Dialog dialog = new Dialog("Jsem hladový.");

        dialog.pridejMoznost(
                "Máš nějaký klíč?",
                "Přines mi rýžovou kouli.",
                "zahaj"
        );

        sato.pridejDialog(StavUkolu.NEZAHAJEN, dialog);

        Lokace zahrada = new Lokace(
                5, "Kamenná zahrada", "Zahrada chrámu."
        );

        zahrada.pridejPostavu(sato);

        PrikazMluv prikaz = new PrikazMluv();

        prikaz.proved("sato", zahrada);

        String vysledek = prikaz.zpracujVolbu(1);

        assertEquals(StavUkolu.ZAHAJEN, ukol.getStav());
        assertTrue(vysledek.contains("Přines mi rýžovou kouli."));
        assertTrue(vysledek.contains("Úkol zahájen"));
        assertNull(prikaz.getAktivniPostava());
    }

    @Test
    void testNeplatnaVolbaDialogu() {
        Predmet klic = new Predmet(
                "klic", "Bronzový klíč",
                true, "dvere", true, "Starý klíč.", "Starý klíč."
        );

        Ukol ukol = new Ukol(
                "Přines Satovi rýžovou kouli",
                "koule", klic
        );

        Postava sato = new Postava(
                "sato", "Starý mnich Sato",
                "Hladový mnich.", ukol
        );

        Dialog dialog = new Dialog("Jsem hladový.");

        dialog.pridejMoznost(
                "Máš nějaký klíč?",
                "Přines mi rýžovou kouli.",
                "zahaj"
        );

        sato.pridejDialog(StavUkolu.NEZAHAJEN, dialog);

        Lokace zahrada = new Lokace(
                5, "Kamenná zahrada", "Zahrada chrámu."
        );

        zahrada.pridejPostavu(sato);

        PrikazMluv prikaz = new PrikazMluv();

        prikaz.proved("sato", zahrada);

        String vysledek = prikaz.zpracujVolbu(99);
        assertTrue(prikaz.zpracujVolbu(0).contains("Neplatná volba."));
        assertTrue(prikaz.zpracujVolbu(-1).contains("Neplatná volba."));

        assertTrue(vysledek.contains("Neplatná volba."));
        assertTrue(vysledek.contains("1) Máš nějaký klíč?"));
        assertSame(sato, prikaz.getAktivniPostava());
        assertEquals(StavUkolu.NEZAHAJEN, ukol.getStav());
    }

    @Test
    void testUkonceniDialogu() {
        Predmet klic = new Predmet(
                "klic", "Bronzový klíč",
                true, "dvere", true, "Starý klíč.", "Starý klíč."
        );

        Ukol ukol = new Ukol(
                "Přines Satovi rýžovou kouli",
                "koule", klic
        );

        Postava sato = new Postava(
                "sato", "Starý mnich Sato",
                "Hladový mnich.", ukol
        );

        Dialog dialog = new Dialog("Jsem hladový.");

        dialog.pridejMoznost(
                "Na shledanou.",
                "Opatruj se.",
                "konec"
        );

        sato.pridejDialog(StavUkolu.NEZAHAJEN, dialog);

        Lokace zahrada = new Lokace(
                5, "Kamenná zahrada", "Zahrada chrámu."
        );

        zahrada.pridejPostavu(sato);

        PrikazMluv prikaz = new PrikazMluv();

        prikaz.proved("sato", zahrada);

        String vysledek = prikaz.zpracujVolbu(1);

        assertEquals("Opatruj se.", vysledek);
        assertNull(prikaz.getAktivniPostava());
        assertEquals(StavUkolu.NEZAHAJEN, ukol.getStav());

        assertEquals(
                "Právě s nikým nemluvíš.",
                prikaz.zpracujVolbu(1)
        );
    }

    @Test
    void testZobrazeniStavuUkolu() {
        Predmet klic = new Predmet(
                "klic", "Bronzový klíč",
                true, "dvere", true, "Starý klíč.", "Starý klíč."
        );

        Ukol ukol = new Ukol(
                "Přines Satovi rýžovou kouli",
                "koule", klic
        );

        PrikazUkol prikaz = new PrikazUkol();

        java.util.List<Ukol> ukoly = java.util.List.of(ukol);

        assertEquals(
                "Zatím nemáš žádné úkoly.",
                prikaz.proved(ukoly)
        );

        ukol.zahaj();

        assertTrue(prikaz.proved(ukoly).contains("probíhá"));

        ukol.spln();

        assertTrue(prikaz.proved(ukoly).contains("splněno"));
    }

    @Test
    void testNacteniNPC() throws Exception {
        NacitaniDat nacitac = new NacitaniDat();

        nacitac.nactiPredmety();
        nacitac.nactiUkoly();
        nacitac.nactiPostavy();
        nacitac.nactiDialogy();
        nacitac.nactiLokace();

        Lokace zahrada = null;

        for (Lokace lokace : nacitac.getLokace()) {
            if (lokace.getCislo() == 5) {
                zahrada = lokace;
                break;
            }
        }

        assertNotNull(zahrada);

        Postava sato = zahrada.najdiPostavu("sato");

        assertNotNull(sato);
        assertNotNull(sato.getUkol());

        assertEquals(
                StavUkolu.NEZAHAJEN,
                sato.getUkol().getStav()
        );

        assertEquals(
                "koule",
                sato.getUkol().getPozadovanyPredmet()
        );

        assertEquals(
                "klic",
                sato.getUkol().getOdmena().getKlicoveSlovo()
        );

        assertNotNull(sato.getDialog(StavUkolu.NEZAHAJEN));
        assertNotNull(sato.getDialog(StavUkolu.ZAHAJEN));
        assertNotNull(sato.getDialog(StavUkolu.SPLNEN));
    }


    @Test
    void testMluvBezJmena() {
        Lokace zahrada = new Lokace(5, "Kamenná zahrada", "Zahrada chrámu.");
        PrikazMluv prikaz = new PrikazMluv();

        assertEquals("S kým chceš mluvit?", prikaz.proved("", zahrada));
        assertEquals("S kým chceš mluvit?", prikaz.proved("   ", zahrada));
        assertEquals("S kým chceš mluvit?", prikaz.proved(null, zahrada));
        assertNull(prikaz.getAktivniPostava());
    }

    @Test
    void testMluvSNepritomnouPostavou() {
        Lokace zahrada = new Lokace(5, "Kamenná zahrada", "Zahrada chrámu.");
        PrikazMluv prikaz = new PrikazMluv();

        assertEquals("Tady s nikým takovým mluvit nemůžeš.",
                prikaz.proved("sato", zahrada));
        assertNull(prikaz.getAktivniPostava());
    }

    @Test
    void testPostavaBezDialogu() {
        Predmet klic = new Predmet("klic", "Bronzový klíč",
                true, "dvere", true, "Starý klíč.", "Starý klíč.");
        Ukol ukol = new Ukol("Přines Satovi rýžovou kouli", "koule", klic);
        Postava sato = new Postava("sato", "Starý mnich Sato", "Hladový mnich.", ukol);
        Lokace zahrada = new Lokace(5, "Kamenná zahrada", "Zahrada chrámu.");
        zahrada.pridejPostavu(sato);
        PrikazMluv prikaz = new PrikazMluv();

        assertEquals("Tato postava s tebou nemá o čem mluvit.",
                prikaz.proved("sato", zahrada));
        assertNull(prikaz.getAktivniPostava());
        assertEquals(StavUkolu.NEZAHAJEN, ukol.getStav());
    }

    @Test
    void testPokracovaniDialoguBezZmenyUkolu() {
        Predmet klic = new Predmet("klic", "Bronzový klíč",
                true, "dvere", true, "Starý klíč.", "Starý klíč.");
        Ukol ukol = new Ukol("Přines Satovi rýžovou kouli", "koule", klic);
        Postava sato = new Postava("sato", "Starý mnich Sato", "Hladový mnich.", ukol);
        Dialog dialog = new Dialog("Jsem hladový.");
        dialog.pridejMoznost("Co se stalo?", "Chrám vyhořel.", "none");
        sato.pridejDialog(StavUkolu.NEZAHAJEN, dialog);
        Lokace zahrada = new Lokace(5, "Kamenná zahrada", "Zahrada chrámu.");
        zahrada.pridejPostavu(sato);
        PrikazMluv prikaz = new PrikazMluv();
        prikaz.proved("sato", zahrada);

        String vysledek = prikaz.zpracujVolbu(1);

        assertTrue(vysledek.contains("Chrám vyhořel."));
        assertTrue(vysledek.contains("1) Co se stalo?"));
        assertSame(sato, prikaz.getAktivniPostava());
        assertEquals(StavUkolu.NEZAHAJEN, ukol.getStav());
    }
}
