import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
public class Task6 {
    static class Circle {
        double radius;
        Circle(double radius) {
            this.radius = radius;
        }
        double area() {
            return Math.PI * radius * radius;
        }
        double circumference() {
            return 2 * Math.PI * radius;
        }
    }
    public static void main(String[] args) {
        Scanner vvod = new Scanner(System.in).useLocale(Locale.US);
        int kolvo = vvod.nextInt();
        List<Circle> krugi = new ArrayList<>();
        for (int i = 0; i < kolvo; i++) {
            krugi.add(new Circle(vvod.nextDouble()));
        }
        for (Circle krug : krugi) {
            System.out.printf(Locale.US, "%.2f %.2f%n", krug.area(), krug.circumference());
        }
    }
}
