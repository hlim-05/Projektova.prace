package Testy;

import Logika.HerniPlan;
import Logika.Lokace;
import Logika.PrikazHeslo;
import Logika.Smer;
import Logika.StavVychodu;
import Logika.Vychod;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PrikazHesloTest {

    private HerniPlan plan;
    private PrikazHeslo prikaz;
    private Lokace krypta;
    private Lokace svatyne;
    private Vychod dvere;
    private Vychod zpet;

    @BeforeEach
    void nastaveni() {
        plan = new HerniPlan();
        prikaz = new PrikazHeslo(plan);
        // Připravíme vlastní dvojici lokací, abychom netestovali pohyb hráče.
        krypta = new Lokace(6, "Krypta", "Popis krypty.");
        svatyne = new Lokace(7, "Svatyně", "Popis svatyně.");
        dvere = new Vychod(svatyne, StavVychodu.HESLO, "1868");
        zpet = new Vychod(krypta, StavVychodu.HESLO, "1868");
        krypta.setVychod(Smer.VYCHOD, dvere);
        svatyne.setVychod(Smer.ZAPAD, zpet);
        plan.setAktualniLokace(krypta);
    }

    @Test
    void hesloMimoKryptu() {
        plan.setAktualniLokace(new Lokace(1, "Nádvoří", "Popis."));

        assertEquals("Tady žádné heslo zadávat nemusíš.",
                prikaz.provedPrikaz("1111"));
        assertEquals(0, plan.getPromenne().getSpatnePokusy());
        assertFalse(plan.isProhra());
    }

    @Test
    void hesloBezArgumentu() {
        assertEquals("Jaké heslo?", prikaz.provedPrikaz());
        assertEquals(0, plan.getPromenne().getSpatnePokusy());
        assertEquals(StavVychodu.HESLO, dvere.getStav());
        assertFalse(plan.isProhra());
    }

    @Test
    void nespravneHesloNeodemkneDvere() {
        assertEquals("Nesprávné heslo.", prikaz.provedPrikaz("1111"));
        assertEquals(1, plan.getPromenne().getSpatnePokusy());
        assertEquals(StavVychodu.HESLO, dvere.getStav());
        assertEquals(StavVychodu.HESLO, zpet.getStav());
        assertFalse(plan.isProhra());
    }

    @Test
    void tretiSpatneHesloZpusobiProhru() {
        prikaz.provedPrikaz("1111");
        prikaz.provedPrikaz("2222");
        assertEquals(2, plan.getPromenne().getSpatnePokusy());
        assertFalse(plan.isProhra());

        assertTrue(prikaz.provedPrikaz("3333").contains("zapečetily"));
        assertEquals(3, plan.getPromenne().getSpatnePokusy());
        assertTrue(plan.isProhra());
    }

    @Test
    void spravneHesloOdemkneObaSmery() {
        assertEquals("Heslo je správné. Dveře do Svatyně se otevřely.",
                prikaz.provedPrikaz("1868"));
        assertEquals(StavVychodu.VOLNY, dvere.getStav());
        assertEquals(StavVychodu.VOLNY, zpet.getStav());
        assertEquals(0, plan.getPromenne().getSpatnePokusy());
        assertSame(krypta, plan.getAktualniLokace());
        assertFalse(plan.isProhra());
    }

    @Test
    void opakovaneSpravneHeslo() {
        prikaz.provedPrikaz("1868");

        assertEquals("Dveře do Svatyně už jsou odemčené.",
                prikaz.provedPrikaz("1868"));
        assertEquals(StavVychodu.VOLNY, dvere.getStav());
        assertEquals(StavVychodu.VOLNY, zpet.getStav());
        assertEquals(0, plan.getPromenne().getSpatnePokusy());
        assertFalse(plan.isProhra());
    }

    @Test
    void spravneHesloBezVychodu() {
        plan.setAktualniLokace(new Lokace(6, "Krypta", "Bez východu."));

        assertEquals("Žádné dveře tímto směrem tu nejsou.",
                prikaz.provedPrikaz("1868"));
        assertEquals(0, plan.getPromenne().getSpatnePokusy());
        assertFalse(plan.isProhra());
    }
}
