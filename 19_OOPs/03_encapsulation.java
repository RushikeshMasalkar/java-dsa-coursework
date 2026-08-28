/*
 * OOP TOPIC 3: ENCAPSULATION
 *
 * Encapsulation keeps data private and allows controlled access through methods.
 * private fields cannot be changed directly from outside the class.
 * Getters read data and setters validate changes.
 */
class encapsulation {
    static class BankAccount {
        private String owner;
        private double balance;

        BankAccount(String owner, double openingBalance) {
            this.owner = owner;
            if (openingBalance >= 0) {
                this.balance = openingBalance;
            }
        }

        public String getOwner() {
            return owner;
        }

        public double getBalance() {
            return balance;
        }

        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
            }
        }

        public boolean withdraw(double amount) {
            if (amount <= 0 || amount > balance) {
                return false;
            }
            balance -= amount;
            return true;
        }
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount("Maya", 1000);
        account.deposit(500);
        System.out.println(account.getOwner() + " has Rs. " + account.getBalance());
        System.out.println("Withdraw successful: " + account.withdraw(300));
        System.out.println("Final balance: Rs. " + account.getBalance());
    }
}
