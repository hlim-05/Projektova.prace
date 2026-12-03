import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean konec = false;
        Scanner scanner = new Scanner(System.in);
        hra hra = new hra();
        while (!konec) {
            String radek = scanner.nextLine();
            System.out.println(hra.zpracuj(radek));
        }
    }
}