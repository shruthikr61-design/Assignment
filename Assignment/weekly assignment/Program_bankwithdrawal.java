

class BankAccount {

    String accountHolder;
    double balance;

    // Constructor
    BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Withdrawal method
    void withdraw(double amount) {

        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Current Balance: " + balance);
        System.out.println("Withdrawal Amount: " + amount);

        try {
            if (amount < 0) {
                throw new IllegalArgumentException(
                    "Invalid withdrawal amount!"
                );
            }

            if (amount > balance) {
                throw new ArithmeticException(
                    "Insufficient balance!"
                );
            }

            balance = balance - amount;

            System.out.println("Remaining Balance: " + balance);

        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } finally {
            System.out.println("Transaction process completed");
        }
    }
}

public class Program_bankwithdrawal {
    public static void main(String[] args) {

        BankAccount account = new BankAccount("Rahul", 10000);

        account.withdraw(3000);
    }
}