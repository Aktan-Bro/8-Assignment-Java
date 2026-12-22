import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Task3 {
    static class Rectangle {
        int shirina, vysota;
        Rectangle(int shirina, int vysota) {
            this.shirina = shirina;
            this.vysota = vysota;
        }
        int area() {
            return shirina * vysota;
        }
    }
    public static void main(String[] args) {
        Scanner vvod = new Scanner(System.in);
        int kolvo = vvod.nextInt();
        List<Rectangle> figurki = new ArrayList<>();
        for (int i = 0; i < kolvo; i++) {
            figurki.add(new Rectangle(vvod.nextInt(), vvod.nextInt()));
        }
        for (Rectangle pryam : figurki) {
            System.out.println(pryam.area());
        }
    }
}
