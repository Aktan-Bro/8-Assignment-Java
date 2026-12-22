import java.util.Scanner;
public class Task8 {
    static class Fraction {
        int chislitel;
        int znamenatel;
        Fraction(int chislitel, int znamenatel) {
            if (znamenatel == 0) {
                throw new IllegalArgumentException("Denominator cannot be zero.");
            }
            if (znamenatel < 0) {
                chislitel = -chislitel;
                znamenatel = -znamenatel;
            }
            int nod = gcd(Math.abs(chislitel), Math.abs(znamenatel));
            this.chislitel = chislitel / nod;
            this.znamenatel = znamenatel / nod;
        }
        Fraction add(Fraction drugaya) {
            int verh = this.chislitel * drugaya.znamenatel + drugaya.chislitel * this.znamenatel;
            int niz = this.znamenatel * drugaya.znamenatel;
            return new Fraction(verh, niz);
        }
        private static int gcd(int a, int b) {
            while (b != 0) {
                int ost = a % b;
                a = b;
                b = ost;
            }
            return a == 0 ? 1 : a;
        }
        @Override
        public String toString() {
            return chislitel + "/" + znamenatel;
        }
    }
    public static void main(String[] args) {
        Scanner vvod = new Scanner(System.in);
        Fraction drob1 = new Fraction(vvod.nextInt(), vvod.nextInt());
        Fraction drob2 = new Fraction(vvod.nextInt(), vvod.nextInt());
        System.out.println(drob1.add(drob2));
    }
}
