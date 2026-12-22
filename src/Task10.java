import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
public class Task10 {
    static class Book {
        String nazvanie;
        String avtor;
        int god;
        Book(String nazvanie, String avtor, int god) {
            this.nazvanie = nazvanie;
            this.avtor = avtor;
            this.god = god;
        }
    }
    public static void main(String[] args) {
        Scanner vvod = new Scanner(System.in);
        int kolvo = Integer.parseInt(vvod.nextLine().trim());
        List<Book> polka = new ArrayList<>();
        for (int i = 0; i < kolvo; i++) {
            String stroka = vvod.nextLine().trim();
            String[] kuski = stroka.split("\\s+");
            int god = Integer.parseInt(kuski[kuski.length - 1]);
            String avtor = kuski[kuski.length - 2];
            String nazvanie = String.join(" ", Arrays.copyOfRange(kuski, 0, kuski.length - 2));
            polka.add(new Book(nazvanie, avtor, god));
        }
        for (Book kniga : polka) {
            if (kniga.god > 2000) {
                System.out.println(kniga.nazvanie + " " + kniga.avtor + " " + kniga.god);
            }
        }
    }
}
