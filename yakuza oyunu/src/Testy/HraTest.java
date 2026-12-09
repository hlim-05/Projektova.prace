
package Testy;

import Logika.Hra;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

class HraTest {

    private Hra hra;

    @BeforeEach
    void nastaveni() {
        hra = new Hra();
    }

    @Test
    void prikazInventar() {
        assertEquals("Nemáš u sebe nic.", hra.zpracuj("inventar"));
    }

    @Test
    void neznamyPrikaz() {
        assertEquals("Neznamy prikaz.", hra.zpracuj("neco"));
    }

    @Test
    void pouzijBezPredmetu() {
        assertEquals(
                "Tento předmět nemáš.",
                hra.zpracuj("pouzij pochoden")
        );
    }

    @Test
    void neuplnyPrikazPouzij() {
        assertEquals("Neznamy prikaz.", hra.zpracuj("pouzij"));
    }

    @Test
    void doKryptyJePotrebaZapalenouPochoden() {
        assertTrue(hra.zpracuj("jdi východ").contains("Jidelna"));
        assertTrue(hra.zpracuj("prozkoumej skříňka").contains("našel"));
        assertTrue(hra.zpracuj("vezmi pochodeň").contains("Vzal jsi"));
        assertEquals("Je tam tma, schody nevidíš.", hra.zpracuj("jdi dolů"));
        assertEquals("Zapálil jsi pochodeň.", hra.zpracuj("použij pochodeň"));
        assertTrue(hra.zpracuj("jdi dolů").contains("Krypta"));
    }

    @Test
    void predaniPredmetuViceSlovy() {
        hra.zpracuj("jdi vychod");
        assertTrue(hra.zpracuj("vezmi rýžová koule").contains("Vzal jsi"));
        hra.zpracuj("jdi zapad");
        hra.zpracuj("jdi zapad");
        assertTrue(hra.zpracuj("mluv sato").contains("1)"));
        assertTrue(hra.zpracuj("dej rýžová koule sato").contains("Úkol splněn"));
    }
}
