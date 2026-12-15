package UiText;

import Logika.IHra;
import java.util.Scanner;

public class TextoveRozhrani {
    private final IHra hra;
    private final Scanner scanner;

    public TextoveRozhrani(IHra hra, Scanner scanner) {
        this.hra = hra;
        this.scanner = scanner;
    }

    public void hraj() {
        System.out.println(hra.vratUvitani());

        while (!hra.konecHry() && scanner.hasNextLine()) {
            System.out.print("> ");
            String radek = scanner.nextLine();
            System.out.println(hra.zpracujPrikaz(radek));
        }

        System.out.println(hra.vratEpilog());
    }
}