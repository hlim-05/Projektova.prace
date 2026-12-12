package Testy;

import Logika.Hra;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

// POZOR: testy mažou soubor ulozena_hra.txt, tedy i vaši skutečnou uloženou hru.
class UlozeniTest {

    private static final Path SOUBOR = Path.of("yakuza oyunu/ulozena_hra.txt");

    @BeforeEach
    @AfterEach
    void uklid() throws IOException {
        Files.deleteIfExists(SOUBOR);
    }

    @Test
    void nactiBezSouboru() {
        assertEquals("Žádná uložená hra nebyla nalezena.", new Hra().zpracujPrikaz("nacti"));
    }

    @Test
    void polohaInventarASkrinka() {
        Hra hra = new Hra();
        hra.zpracujPrikaz("jdi vychod");
        hra.zpracujPrikaz("prozkoumej skrinka");
        hra.zpracujPrikaz("vezmi pochoden");
        hra.zpracujPrikaz("uloz");
        hra.zpracujPrikaz("jdi zapad");
        hra.zpracujPrikaz("poloz pochoden");

        assertTrue(hra.zpracujPrikaz("nacti").contains("Jidelna"));
        assertTrue(hra.zpracujPrikaz("inventar").contains("pochodeň"));
        assertFalse(hra.zpracujPrikaz("prozkoumej skrinka").contains("našel"));
    }

    @Test
    void ukolKlicADverePoRestartu() {
        Hra hra = new Hra();
        hra.zpracujPrikaz("jdi vychod");
        hra.zpracujPrikaz("prozkoumej stul");
        assertTrue(hra.zpracujPrikaz("vezmi koule").contains("Vzal jsi"));
        hra.zpracujPrikaz("jdi zapad");
        hra.zpracujPrikaz("jdi zapad");
        hra.zpracujPrikaz("mluv sato");
        hra.zpracujPrikaz("2");
        hra.zpracujPrikaz("dej koule sato");
        hra.zpracujPrikaz("jdi vychod");
        hra.zpracujPrikaz("jdi sever");
        hra.zpracujPrikaz("jdi vychod");          // odemkne dveře klíčem
        hra.zpracujPrikaz("uloz");

        Hra nova = new Hra();                      // jako po restartu
        nova.zpracujPrikaz("nacti");
        assertEquals("Nemáš u sebe nic.", nova.zpracujPrikaz("inventar"));
        assertTrue(nova.zpracujPrikaz("ukol").contains("splněno"));
        assertTrue(nova.zpracujPrikaz("jdi zapad").contains("Archiv"));
        assertTrue(nova.zpracujPrikaz("jdi vychod").contains("Opatova komnata"));
    }

    @Test
    void pocitadloHeslaSeUklada() {
        Hra hra = new Hra();
        hra.zpracujPrikaz("jdi vychod");
        hra.zpracujPrikaz("prozkoumej skrinka");
        hra.zpracujPrikaz("vezmi pochoden");
        hra.zpracujPrikaz("jdi dolu");
        hra.zpracujPrikaz("heslo 0000");
        hra.zpracujPrikaz("heslo 1111");
        hra.zpracujPrikaz("uloz");

        Hra nova = new Hra();
        nova.zpracujPrikaz("nacti");
        nova.zpracujPrikaz("heslo 2222");
        assertTrue(nova.konecHry());
    }

    @Test
    void poskozenySouborHruNezmeni() throws IOException {
        Files.writeString(SOUBOR, "poloha;99\n");
        Hra hra = new Hra();
        hra.zpracujPrikaz("jdi vychod");
        assertTrue(hra.zpracujPrikaz("nacti").startsWith("Uloženou hru se nepodařilo"));
        assertTrue(hra.zpracujPrikaz("rozhledni se").contains("Jidelna"));
    }
}
