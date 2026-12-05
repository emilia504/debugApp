public class BankAccount {
    private final String owner;
    private double balance;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public void makeTransfer(BankAccount receiver, double amount) {
        System.out.println("\nRozpoczynam przelew: " + amount + " PLN");

        if (amount > 1000) {
            // System.out.println("Duży przelew! Naliczam prowizję 5%");

            double commission = amount * 0.05;
            double totalCost = amount + commission;

            if (balance >= totalCost) {
                balance -= totalCost;
                receiver.balance += amount;

                // System.out.println("Prowizja: " + commission + " PLN");
                // System.out.println("Przelew wykonany z prowizją.");
            } else {
                System.out.println("Brak środków na przelew i prowizję!");
            }
        } else {
            // System.out.println("Standardowy przelew bez prowizji.");

            if (balance >= amount) {
                balance -= amount;
                receiver.balance += amount;

                System.out.println("Przelew wykonany!");
            } else {
                System.out.println("Brak wystarczających środków!");
            }
        }

        System.out.println("Saldo nadawcy: " + balance + " PLN");
        System.out.println("Saldo odbiorcy: " + receiver.balance + " PLN");
    }
}
