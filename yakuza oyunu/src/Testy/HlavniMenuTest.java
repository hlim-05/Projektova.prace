package Testy;

import UiText.Start;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class HlavniMenuTest {

    private static final Path SOUBOR =
            Path.of("yakuza oyunu/ulozena_hra.txt");

    private byte[] zaloha;

    @BeforeEach
    void pripravTest() throws IOException {
        zaloha = Files.exists(SOUBOR)
                ? Files.readAllBytes(SOUBOR)
                : null;

        Files.deleteIfExists(SOUBOR);
    }

    @AfterEach
    void obnovSoubor() throws IOException {
        Files.deleteIfExists(SOUBOR);

        if (zaloha != null) {
            Files.write(SOUBOR, zaloha);
        }
    }

    private String spustProgram(String prikazy) {
        InputStream puvodniVstup = System.in;
        PrintStream puvodniVystup = System.out;

        ByteArrayOutputStream vystup =
                new ByteArrayOutputStream();

        try (PrintStream testovaciVystup =
                     new PrintStream(vystup, true,
                             StandardCharsets.UTF_8)) {

            System.setIn(new ByteArrayInputStream(
                    prikazy.getBytes(StandardCharsets.UTF_8)));

            System.setOut(testovaciVystup);

            Start.main(new String[0]);

            return vystup.toString(StandardCharsets.UTF_8);

        } finally {
            System.setIn(puvodniVstup);
            System.setOut(puvodniVystup);
        }
    }

    @Test
    void ukonceniProgramu() {
        String vystup = spustProgram("3\n");

        assertTrue(vystup.contains("Z POPELA"));
        assertTrue(vystup.contains("1. Začít novou hru"));
        assertTrue(vystup.contains("2. Načíst uloženou hru"));
        assertTrue(vystup.contains("3. Konec"));
        assertTrue(vystup.contains("Na shledanou!"));
        assertFalse(vystup.contains("Popelove nadvori"));
    }

    @Test
    void spusteniNoveHry() {
        String vystup = spustProgram("1\nkonec\n");

        assertTrue(vystup.contains("Popelove nadvori"));
        assertTrue(vystup.contains("Hra byla ukončena."));
    }

    @Test
    void neplatneVolby() {
        String vystup = spustProgram("4\nabc\n\n3\n");

        assertEquals(3, vystup.split(
                "Neplatná volba", -1).length - 1);

        assertTrue(vystup.contains("Na shledanou!"));
    }

    @Test
    void nacteniBezSouboru() {
        String vystup = spustProgram("2\n3\n");

        assertTrue(vystup.contains(
                "Žádná uložená hra nebyla nalezena."));

        assertTrue(vystup.contains("Na shledanou!"));
        assertFalse(vystup.contains("Hra byla načtena."));
    }

    @Test
    void poskozenySouborIOException() throws IOException {
        Files.writeString(SOUBOR, "NEPLATNY_OBSAH\n");

        String vystup = spustProgram("2\n3\n");

        assertTrue(vystup.contains(
                "Uloženou hru se nepodařilo načíst"));

        assertTrue(vystup.contains("Na shledanou!"));
        assertFalse(vystup.contains("Hra byla načtena."));
    }

    @Test
    void poskozenySouborRuntimeException()
            throws IOException {

        Files.writeString(SOUBOR, "poloha;abc\n");

        String vystup = spustProgram("2\n3\n");

        assertTrue(vystup.contains(
                "Uloženou hru se nepodařilo načíst"));

        assertTrue(vystup.contains("Na shledanou!"));
        assertFalse(vystup.contains("Hra byla načtena."));
    }

    @Test
    void nacteniExistujiciHry() {
        String ulozeni = spustProgram(
                "1\n"
                        + "jdi vychod\n"
                        + "prozkoumej stul\n"
                        + "vezmi koule\n"
                        + "prozkoumej skrinka\n"
                        + "vezmi pochoden\n"
                        + "uloz\n"
                        + "konec\n");

        assertTrue(ulozeni.contains("Hra byla uložena."));
        assertTrue(Files.exists(SOUBOR));

        String vystup = spustProgram(
                "2\ninventar\nkonec\n");

        assertTrue(vystup.contains("Hra byla načtena."));
        assertTrue(vystup.contains("Jidelna"));
        assertTrue(vystup.contains(
                "Inventar obsahuje: rýžová koule, pochodeň"));

        assertTrue(vystup.contains("Hra byla ukončena."));
    }

    @Test
    void ukonceniVstupu() {
        String vystup = spustProgram("");

        assertTrue(vystup.contains("Z POPELA"));
        assertFalse(vystup.contains("Popelove nadvori"));
    }
}