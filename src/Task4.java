import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Task4 {
    static class Temperature {
        String gorod;
        int gradus;
        Temperature(String gorod, int gradus) {
            this.gorod = gorod;
            this.gradus = gradus;
        }
        int getTemperature() {
            return gradus;
        }
        public String toString() {
            return gorod + " " + gradus;
        }
    }
    public static void main(String[] args) {
        Scanner vvod = new Scanner(System.in);
        int kolvo = vvod.nextInt();
        List<Temperature> zapisi = new ArrayList<>();
        for (int i = 0; i < kolvo; i++) {
            zapisi.add(new Temperature(vvod.next(), vvod.nextInt()));
        }
        int maksGradus = Integer.MIN_VALUE;
        for (Temperature temp : zapisi) {
            if (temp.getTemperature() > maksGradus) {
                maksGradus = temp.getTemperature();
            }
        }
        for (Temperature temp : zapisi) {
            if (temp.getTemperature() == maksGradus) {
                System.out.println(temp);
            }
        }
    }
}
