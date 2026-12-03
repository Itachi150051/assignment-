public class BankAccountMain {
    // the diffrence between classes and opjects that classes are the plubrint that
    // can be shered by other classes , n object is a concrete instance created from
    // that blueprint.
    // in this example were using a class named bankaccount and where makeing an
    // istents (opject) caled account1 and account too...
    public static void main(String[] args) {
        // Create an account using the constructor
        BankAccount account = new BankAccount("ACC001", "Alice", 500.0);

        System.out.println("=== Initial state ===");
        account.printDetails();

        // Deposit money
        System.out.println("\n=== Depositing 250 ===");
        account.deposit(250);
        account.printDetails();

        // Withdraw money (enough funds)
        System.out.println("\n=== Withdrawing 100 ===");
        account.withdraw(100);
        account.printDetails();

        // Withdraw too much (should print "Insufficient funds")
        System.out.println("\n=== Withdrawing 5000 ===");
        account.withdraw(5000);
        account.printDetails();

        // A second account to show each object keeps its own data
        BankAccount account2 = new BankAccount("ACC002", "Bob", 1000.0);
        System.out.println("\n=== Second account ===");
        account2.printDetails();
    }
}