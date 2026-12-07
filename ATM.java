
class ATM {
    private int accountNumber;
    private int pin;
    private double balance;

    ATM(int accountNumber, int pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    boolean verifyPin(int enteredPin) {
        return pin == enteredPin;
    }

    void withdraw(int enteredPin, double amount) {
        if (verifyPin(enteredPin)) {
            if (amount > 0 && amount <= balance) {
                balance = balance - amount;
                System.out.println("Withdrawal successful");
            } else {
                System.out.println("Invalid amount or insufficient balance");
            }
        } else {
            System.out.println("Incorrect PIN");
        }
    }

    void checkBalance(int enteredPin) {
        if (verifyPin(enteredPin)) {
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Available Balance: " + balance);
        } else {
            System.out.println("Incorrect PIN");
        }
    }

    public static void main(String[] args) {
        ATM a = new ATM(101, 1234, 10000);

        a.withdraw(1234, 2000);
        a.checkBalance(1234);

        a.withdraw(1111, 1000);
    }
}
