// Name: Justina Safowaa
// Student ID: 22482486
// Question: 1 (Encapsulation)

public class WalletTest{
    public static void main(String[] args) {
        MoMoWallet wallet = new MoMoWallet("Safowaa Justina", "0241234567", "1234", 0.0);

        System.out.println("Owner: " + wallet.getOwnerName());
        System.out.println("Phone: " + wallet.getPhoneNumber());
        System.out.println("Initial balance: " + wallet.getBalance());

        // Withdraw when balance is 0
        System.out.println("Withdraw 50 at 0 balance: " + wallet.withdraw(50.0, "1234"));

        // Deposit and test daily limit (5000.0)
        wallet.deposit(7000.0);
        System.out.println("Balance after deposit: " + wallet.getBalance());
        System.out.println("Withdraw 4000: " + wallet.withdraw(4000.0, "1234"));
        System.out.println("Withdrawn today: " + wallet.getWithdrawnToday());
        System.out.println("Withdraw 2000 (should fail limit): " + wallet.withdraw(2000.0, "1234"));
        System.out.println("Final balance: " + wallet.getBalance());
    }
}