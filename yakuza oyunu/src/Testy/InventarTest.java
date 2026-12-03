package Testy;

import Logika.Inventar;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InventarTest {

    private Inventar inventar;

    @BeforeEach
    void setUp() {
        inventar = new Inventar();
    }

    @Test
    void vezmi() {
        inventar.vezmi("klic");
        assertTrue(inventar.obsahuje().contains("klic"));

        inventar.vezmi("mec");
        String vypis = inventar.obsahuje();
        assertTrue(vypis.contains("klic"));
        assertTrue(vypis.contains("mec"));
    }

    @Test
    void vezmiStejnouVecDvakrat() {
        inventar.vezmi("klic");
        inventar.vezmi("klic");

        // po jednom položení musí zůstat ještě jeden
        assertEquals("klic", inventar.poloz("klic"));
        assertEquals("klic", inventar.poloz("klic"));
        assertNull(inventar.poloz("klic"));
    }

    @Test
    void poloz() {
        inventar.vezmi("klic");

        assertEquals("klic", inventar.poloz("klic"));
        assertFalse(inventar.obsahuje().contains("klic"));
    }

    @Test
    void polozNeexistujiciVec() {
        inventar.vezmi("klic");

        assertNull(inventar.poloz("mec"));
        assertTrue(inventar.obsahuje().contains("klic"));
    }

    @Test
    void polozZPrazdnehoInventare() {
        assertNull(inventar.poloz("klic"));
    }

    @Test
    void obsahuje() {
        inventar.vezmi("klic");
        inventar.vezmi("mec");

        assertEquals("Logika.Inventar obsahuje: klic mec ", inventar.obsahuje());
    }

    @Test
    void obsahujePrazdnyInventar() {
        assertEquals("Logika.Inventar obsahuje: ", inventar.obsahuje());
    }
}