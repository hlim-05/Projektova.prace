/*package Testy;

import Logika.Inventar;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InventarTest2 {

    @Test
    void testPrazdnyInventar() {
        Inventar inventar = new Inventar();

        assertTrue(inventar.inventar.isEmpty());
    }

    @Test
    void testPridaniPredmetu() {
        Inventar inventar = new Inventar();

        inventar.vezmi("koule");

        assertTrue(inventar.inventar.contains("koule"));
        assertEquals(1, inventar.inventar.size());
    }

    @Test
    void testPridaniVicePredmetu() {
        Inventar inventar = new Inventar();

        inventar.vezmi("koule");
        inventar.vezmi("pochoden");
        inventar.vezmi("kniha");

        assertTrue(inventar.inventar.contains("koule"));
        assertTrue(inventar.inventar.contains("pochoden"));
        assertTrue(inventar.inventar.contains("kniha"));
        assertEquals(3, inventar.inventar.size());
    }
    @Test
    void testPolozeniPredmetu() {
        Inventar inventar = new Inventar();
        inventar.vezmi("koule");

        assertEquals("koule", inventar.poloz("koule"));
        assertTrue(inventar.inventar.isEmpty());
    }

    @Test
    void testPolozeniNeexistujicihoPredmetu() {
        Inventar inventar = new Inventar();
        inventar.vezmi("kniha");

        assertNull(inventar.poloz("klic"));
        assertEquals(1, inventar.inventar.size());
        assertTrue(inventar.inventar.contains("kniha"));
    }

    @Test
    void testZachovaniOstatnichPredmetu() {
        Inventar inventar = new Inventar();
        inventar.vezmi("koule");
        inventar.vezmi("pochoden");
        inventar.vezmi("kniha");

        inventar.poloz("koule");

        assertFalse(inventar.inventar.contains("koule"));
        assertTrue(inventar.inventar.contains("pochoden"));
        assertTrue(inventar.inventar.contains("kniha"));
        assertEquals(2, inventar.inventar.size());
    }
    @Test
    void testVypisPrazdnehoInventare() {
        Inventar inventar = new Inventar();

        assertEquals("Inventar obsahuje: ",
                inventar.obsahuje());
    }

    @Test
    void testVypisNaplnenehoInventare() {
        Inventar inventar = new Inventar();

        inventar.vezmi("koule");
        inventar.vezmi("pochoden");
        inventar.vezmi("kniha");

        String vypis = inventar.obsahuje();

        assertTrue(vypis.contains("koule"));
        assertTrue(vypis.contains("pochoden"));
        assertTrue(vypis.contains("kniha"));
    }
}*/