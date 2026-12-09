public class Main {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount();
        BankAccount acc2 = new BankAccount("ACC1001", "John Doe", "Savings", 500.0);
    
        acc1.setAccountNumber("ACC1002");
        acc1.setAccountHolder("Jane Smith");
        acc1.setAccountType("Current");

        System.out.println("Created Account 2 for:" +acc2.getAccountHolder() +" (Balance: " + acc2.getBalance() + ")");

        acc1.dispayAccountDetails();
        acc2.dispayAccountDetails();

        System.out.println("Testing Invalid Transactions");
        acc1.deposit(-100.0); // Invalid deposit
        acc2.withdraw(600.0); // Invalid withdrawal
        acc2.withdraw(-50.0); // Invalid withdrawal
        acc1.withdraw(""); // Empty account holder

        System.out.println("Final Account Details:");
        acc1.dispayAccountDetails();
        acc2.dispayAccountDetails();
    }
}
