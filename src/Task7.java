import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
public class Task7 {
    static class Student {
        String imya;
        int matan;
        int fizra;
        int himiya;
        Student(String imya, int matan, int fizra, int himiya) {
            this.imya = imya;
            this.matan = matan;
            this.fizra = fizra;
            this.himiya = himiya;
        }
        double average() {
            return (matan + fizra + himiya) / 3.0;
        }
        boolean hasPassed() {
            return matan >= 50 && fizra >= 50 && himiya >= 50;
        }
    }
    public static void main(String[] args) {
        Scanner vvod = new Scanner(System.in).useLocale(Locale.US);
        int kolvo = vvod.nextInt();
        List<Student> spisok = new ArrayList<>();
        for (int i = 0; i < kolvo; i++) {
            spisok.add(new Student(
                vvod.next(),
                vvod.nextInt(),
                vvod.nextInt(),
                vvod.nextInt()
            ));
        }
        for (Student chel : spisok) {
            if (chel.hasPassed()) {
                System.out.printf(Locale.US, "%s %.1f%n", chel.imya, chel.average());
            }
        }
    }
}
