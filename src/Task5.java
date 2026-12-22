import java.util.Scanner;
public class Task5 {
    static class BankAccount {
        String nomerScheta;
        int balans;
        BankAccount(String nomerScheta, int balans) {
            this.nomerScheta = nomerScheta;
            this.balans = balans;
        }
        void deposit(int summa) {
            if (summa > 0) {
                balans += summa;
            }
        }
        void withdraw(int summa) {
            if (summa > 0 && summa <= balans) {
                balans -= summa;
            }
        }
    }
    public static void main(String[] args) {
        Scanner vvod = new Scanner(System.in);
        if (!vvod.hasNextInt()) return;
        int nachalnyBalans = vvod.nextInt();
        BankAccount schet = new BankAccount("DEFAULT", nachalnyBalans);
        while (vvod.hasNext()) {
            String deystvie = vvod.next();
            if (!vvod.hasNextInt()) break;
            int summa = vvod.nextInt();
            if (deystvie.equalsIgnoreCase("deposit")) {
                schet.deposit(summa);
            } else if (deystvie.equalsIgnoreCase("withdraw")) {
                schet.withdraw(summa);
            }
        }
        System.out.println(schet.balans);
    }
}
