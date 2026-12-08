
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
}
