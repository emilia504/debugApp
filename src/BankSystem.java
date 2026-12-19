public class BankSystem {
/*8
 * Główna funkcja programu
 * @param args - tablica argumentów
 * @return errorCode - kod błędu
 */
    public static int main(String[] args) {
        BankAccount account1 = new BankAccount("Anna", 10000);
        BankAccount account2 = new BankAccount("Jan", 2000);

        System.out.println("===== SYSTEM BANKOWY =====");
        System.out.println("Saldo początkowe Anny: " + account1.getBalance() + " PLN");
        System.out.println("Saldo początkowe Jana: " + account2.getBalance() + " PLN");

        double[] kwotyPrzelewow = {500, 1000, 1500, 3000};

        for (int i = 0; i < kwotyPrzelewow.length; i++) {
            double kwota = kwotyPrzelewow[i];
            account1.makeTransfer(account2, kwota);
        }

        System.out.println("\n===== KONIEC PROGRAMU =====");
        System.out.println("Saldo Anny: " + account1.getBalance());
        System.out.println("Saldo Jana: " + account2.getBalance());

        return 0;
    }
}
