package UiText;

import Logika.Hra;
import java.io.IOException;
import java.nio.file.NoSuchFileException;
import java.util.Scanner;

public class HlavniMenu {
    private final Scanner scanner;

    public HlavniMenu(Scanner scanner) {
        this.scanner = scanner;
    }

    public void spust() {
        while (true) {
            System.out.println("================================");
            System.out.println("            Z POPELA");
            System.out.println("================================");
            System.out.println("1. Začít novou hru");
            System.out.println("2. Načíst uloženou hru");
            System.out.println("3. Konec");
            System.out.print("Zadej svou volbu: ");

            if (!scanner.hasNextLine()) {
                return;
            }

            switch (scanner.nextLine().trim()) {
                case "1" -> {
                    new TextoveRozhrani(new Hra(), scanner).hraj();
                    return;
                }

                case "2" -> {
                    Hra hra;

                    try {
                        hra = new Hra();
                        hra.nactiUlozenouHru();
                    } catch (NoSuchFileException e) {
                        System.out.println(
                                "Žádná uložená hra nebyla nalezena."
                        );
                        continue;
                    } catch (IOException | RuntimeException e) {
                        System.out.println(
                                "Uloženou hru se nepodařilo načíst: "
                                        + e.getMessage()
                        );
                        continue;
                    }

                    System.out.println("Hra byla načtena.");
                    new TextoveRozhrani(hra, scanner).hraj();
                    return;
                }

                case "3" -> {
                    System.out.println("Na shledanou!");
                    return;
                }

                default -> System.out.println(
                        "Neplatná volba. Zadej 1, 2 nebo 3."
                );
            }
        }
    }
}