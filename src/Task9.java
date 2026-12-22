import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
public class Task9 {
    static class Employee {
        String imya;
        double zarplata;
        Employee(String imya, double zarplata) {
            this.imya = imya;
            this.zarplata = zarplata;
        }
    }
    public static void main(String[] args) {
        Scanner vvod = new Scanner(System.in).useLocale(Locale.US);
        int kolvo = vvod.nextInt();
        List<Employee> shtat = new ArrayList<>();
        double summa = 0;
        for (int i = 0; i < kolvo; i++) {
            String imya = vvod.next();
            double zarplata = vvod.nextDouble();
            shtat.add(new Employee(imya, zarplata));
            summa += zarplata;
        }
        double srednyaya = kolvo > 0 ? summa / kolvo : 0;
        for (Employee rab : shtat) {
            if (rab.zarplata > srednyaya) {
                System.out.println(rab.imya);
            }
        }
    }
}
