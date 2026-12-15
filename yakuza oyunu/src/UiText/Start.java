package UiText;

import java.util.Scanner;

public class Start {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            new HlavniMenu(scanner).spust();
        }
    }
}