import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

public class Task11 {
    static class Date implements Comparable<Date> {
        private int den;
        private int mesyac;
        private int god;
        public Date(int den, int mesyac, int god) {
            this.den = den;
            this.mesyac = mesyac;
            this.god = god;
        }
        public static boolean isLeapYear(int god) {
            return (god % 4 == 0 && god % 100 != 0) || (god % 400 == 0);
        }
        public boolean isValidDate() {
            if (god < 1 || mesyac < 1 || mesyac > 12 || den < 1) {
                return false;
            }
            int[] dniVMesyace = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
            int maksDen = dniVMesyace[mesyac - 1];
            if (mesyac == 2 && isLeapYear(god)) {
                maksDen = 29;
            }
            return den <= maksDen;
        }
        public boolean updateDate(int d, int m, int g) {
            Date kandidat = new Date(d, m, g);
            if (!kandidat.isValidDate()) {
                return false;
            }
            this.den = d;
            this.mesyac = m;
            this.god = g;
            return true;
        }
        public String getDayOfWeek() {
            if (!isValidDate()) {
                throw new IllegalStateException("Invalid date");
            }
            DayOfWeek denNedeli = LocalDate.of(god, mesyac, den).getDayOfWeek();
            return denNedeli.getDisplayName(TextStyle.FULL, Locale.ENGLISH);
        }
        public long calculateDifference(Date drugayaData) {
            if (!this.isValidDate() || !drugayaData.isValidDate()) {
                throw new IllegalArgumentException("Both dates must be valid");
            }
            LocalDate data1 = LocalDate.of(this.god, this.mesyac, this.den);
            LocalDate data2 = LocalDate.of(drugayaData.god, drugayaData.mesyac, drugayaData.den);
            return Math.abs(ChronoUnit.DAYS.between(data1, data2));
        }
        public void printDate() {
            if (!isValidDate()) {
                System.out.println("Invalid Date (" + den + "/" + mesyac + "/" + god + ")");
                return;
            }
            String nazvanieMesyaca = LocalDate.of(god, mesyac, den)
                .getMonth()
                .getDisplayName(TextStyle.FULL, Locale.ENGLISH);
            System.out.println(nazvanieMesyaca + " " + den + ", " + god);
        }
        @Override
        public int compareTo(Date drugaya) {
            if (this.god != drugaya.god) {
                return Integer.compare(this.god, drugaya.god);
            }
            if (this.mesyac != drugaya.mesyac) {
                return Integer.compare(this.mesyac, drugaya.mesyac);
            }
            return Integer.compare(this.den, drugaya.den);
        }
        @Override
        public String toString() {
            return String.format("%04d-%02d-%02d", god, mesyac, den);
        }
    }
    public static void main(String[] args) {
        Date d1 = new Date(1, 1, 2023);
        Date d2 = new Date(29, 2, 2024);
        Date plohaya = new Date(29, 2, 2023);

        System.out.println("d1 valid: " + d1.isValidDate());
        System.out.println("d2 valid: " + d2.isValidDate());
        System.out.println("plohaya valid: " + plohaya.isValidDate());

        if (!plohaya.updateDate(31, 4, 2023)) {
            System.out.println("Error: Failed to update to invalid date April 31, 2023.");
        }
        if (plohaya.updateDate(15, 5, 2023)) {
            System.out.print("Updated date: ");
            plohaya.printDate();
        }
        System.out.println("Day of week for d1: " + d1.getDayOfWeek());
        System.out.println("Day of week for d2: " + d2.getDayOfWeek());
        try {
            System.out.println("Difference between d1 and d2: " + d1.calculateDifference(d2) + " days");
        } catch (IllegalArgumentException oshibka) {
            System.out.println("Error: " + oshibka.getMessage());
        }
        ArrayList<Date> dati = new ArrayList<>();
        dati.add(new Date(10, 3, 2025));
        dati.add(new Date(1, 1, 2023));
        dati.add(new Date(29, 2, 2024));
        dati.add(new Date(5, 3, 2025));
        dati.add(new Date(20, 12, 2022));
        Collections.sort(dati);
        System.out.println("Sorted dates:");
        for (Date d : dati) {
            d.printDate();
        }
    }
}
