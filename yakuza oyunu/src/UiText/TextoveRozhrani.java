package UiText;

import Logika.IHra;
import java.util.Scanner;

public class TextoveRozhrani {
    private final IHra hra;

    public TextoveRozhrani(IHra hra) { this.hra = hra; }

    public void hraj() {
        System.out.println(hra.vratUvitani());
        Scanner scanner = new Scanner(System.in);
        while (!hra.konecHry() && scanner.hasNextLine()) {
            System.out.print("> ");
            String radek = scanner.nextLine();
            System.out.println(hra.zpracujPrikaz(radek));
        }
        System.out.println(hra.vratEpilog());
    }
}