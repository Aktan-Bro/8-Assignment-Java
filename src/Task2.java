import java.util.Locale;
import java.util.Scanner;

public class Task2 {
    static class Point {
        double iks, igrek;

        Point(double iks, double igrek) {
            this.iks = iks;
            this.igrek = igrek;
        }

        double distance(Point drugaya) {
            return Math.hypot(this.iks - drugaya.iks, this.igrek - drugaya.igrek);
        }
    }

    public static void main(String[] args) {
        Scanner vvod = new Scanner(System.in).useLocale(Locale.US);
        Point tochka1 = new Point(vvod.nextDouble(), vvod.nextDouble());
        Point tochka2 = new Point(vvod.nextDouble(), vvod.nextDouble());

        System.out.printf(Locale.US, "%.2f%n", tochka1.distance(tochka2));
    }
}
