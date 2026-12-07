/*package Testy;

import Logika.Hra;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HraTest {

    @Test
    void testPrikazInventar() {
        Hra hra = new Hra();

        hra.inventar.vezmi("koule");

        String vysledek = hra.zpracuj("inventar");

        assertTrue(vysledek.contains("koule"));
    }

    @Test
    void testNeznamyPrikaz() {
        Hra hra = new Hra();

        hra.inventar.vezmi("koule");
        String puvodniInventar = hra.zpracuj("inventar");

        String vysledek = hra.zpracuj("nesmysl");

        assertNotNull(vysledek);
        assertNotEquals(puvodniInventar, vysledek);
        assertEquals(puvodniInventar, hra.zpracuj("inventar"));
    }
    @Test
    void testPrikazPoloz() {
        Hra hra = new Hra();
        hra.inventar.vezmi("koule");

        hra.zpracuj("poloz koule");

        assertFalse(hra.inventar.inventar.contains("koule"));
    }

    @Test
    void testPolozNeexistujiciPredmet() {
        Hra hra = new Hra();
        hra.inventar.vezmi("kniha");

        hra.zpracuj("poloz klic");

        assertEquals(1, hra.inventar.inventar.size());
        assertTrue(hra.inventar.inventar.contains("kniha"));
    }

    @Test
    void testChybejiciArgument() {
        Hra hra = new Hra();
        hra.inventar.vezmi("koule");

        String vysledek = hra.zpracuj("poloz");

        assertNotNull(vysledek);
        assertEquals(1, hra.inventar.inventar.size());
        assertTrue(hra.inventar.inventar.contains("koule"));
    }
    @Test
    void testPrazdnyPrikaz() {
        Hra hra = new Hra();

        assertDoesNotThrow(() -> hra.zpracuj(""));
        assertTrue(hra.inventar.inventar.isEmpty());
    }

    @Test
    void testVezmiBezArgumentu() {
        Hra hra = new Hra();

        assertDoesNotThrow(() -> hra.zpracuj("vezmi"));
        assertTrue(hra.inventar.inventar.isEmpty());
    }

    @Test
    void testNezavisleInventare() {
        Hra hra1 = new Hra();
        Hra hra2 = new Hra();

        hra1.inventar.vezmi("koule");

        assertTrue(hra1.inventar.inventar.contains("koule"));
        assertTrue(hra2.inventar.inventar.isEmpty());
    }
}*/