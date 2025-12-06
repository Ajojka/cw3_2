import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner skaner = new Scanner(System.in);

        System.out.println("Wpisz tekst do zamiany wielkości liter:");
        String tekst = skaner.nextLine();

        StringBuilder nowyTekst = new StringBuilder();

        for (char znak : tekst.toCharArray()) {
            if (Character.isUpperCase(znak)) {
                nowyTekst.append(Character.toLowerCase(znak));
            } else {
                nowyTekst.append(Character.toUpperCase(znak));
            }
        }

        System.out.println("Wynik: " + nowyTekst.toString());
    }
}