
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
        assertEquals("Nemáš u sebe nic.", hra.zpracujPrikaz("inventar"));
    }

    @Test
    void neznamyPrikaz() {
        assertEquals("Tomu nerozumím. Seznam příkazů zobrazíš příkazem nápověda.", hra.zpracujPrikaz("neco"));
    }

    @Test
    void pouzijBezPredmetu() {
        assertEquals(
                "Tento předmět nemáš.",
                hra.zpracujPrikaz("pouzij pochoden oltar")
        );
    }

    @Test
    void neuplnyPrikazPouzij() {
        assertEquals("Co chceš použít a na co?", hra.zpracujPrikaz("pouzij"));
    }

    @Test
    void doKryptyJePotrebaPochoden() {
        assertTrue(hra.zpracujPrikaz("jdi východ").contains("Jidelna"));
        assertEquals("Skříňka. Na dně se ukrývá stará pochodeň.",
                hra.zpracujPrikaz("prozkoumej skříňka"));
        assertEquals("Je tam tma, schody nevidíš.", hra.zpracujPrikaz("jdi dolů"));
        assertTrue(hra.zpracujPrikaz("vezmi pochodeň").contains("Vzal jsi"));
        assertEquals("Co chceš použít a na co?", hra.zpracujPrikaz("použij pochodeň"));
        assertTrue(hra.zpracujPrikaz("jdi dolů").contains("Krypta"));
    }

    @Test
    void pecetLzeZiskatAHruVyhrat() {
        hra.zpracujPrikaz("jdi vychod");
        hra.zpracujPrikaz("prozkoumej skrinka");
        hra.zpracujPrikaz("vezmi pochoden");
        hra.zpracujPrikaz("jdi dolu");
        assertTrue(hra.zpracujPrikaz("jdi vychod 0000").contains("heslo"));
        assertTrue(hra.zpracujPrikaz("jdi vychod 1868").contains("Svatyne"));
        assertTrue(hra.zpracujPrikaz("prozkoumej kostra").contains("pečeť"));
        assertTrue(hra.zpracujPrikaz("vezmi pecet svateho plamene").contains("Vzal jsi"));
        hra.zpracujPrikaz("jdi zapad 1868");
        hra.zpracujPrikaz("jdi nahoru");
        hra.zpracujPrikaz("jdi zapad");
        assertEquals("Zažehl jsi plamen na oltáři.",
                hra.zpracujPrikaz("pouzij pecet svateho plamene na oltar"));
        assertTrue(hra.konecHry());
    }

    @Test
    void predaniPredmetuViceSlovy() {
        hra.zpracujPrikaz("jdi vychod");
        assertTrue(hra.zpracujPrikaz("prozkoumej stul").contains("rýžová koule"));
        assertTrue(hra.zpracujPrikaz("vezmi rýžová koule").contains("Vzal jsi"));
        hra.zpracujPrikaz("jdi zapad");
        hra.zpracujPrikaz("jdi zapad");
        assertTrue(hra.zpracujPrikaz("mluv sato").contains("1)"));
        assertTrue(hra.zpracujPrikaz("dej rýžová koule sato").contains("Úkol splněn"));
    }
}
