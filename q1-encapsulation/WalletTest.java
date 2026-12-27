// Gyimah Richard
// Student ID: 22486365
// Question 1: Encapsulation

public class WalletTest {
    public static void main(String[] args) {

        MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kofi Asare", "0559876543", "4321");

        System.out.println("Valid deposit: " + wallet1.deposit(8000));
        System.out.println("Invalid deposit: " + wallet1.deposit(-100));

        System.out.println("Wrong PIN: " + wallet1.withdraw(500, "9999"));
        System.out.println("Valid withdrawal: " + wallet1.withdraw(2000, "1234"));

        System.out.println("Transfer: " + wallet1.transfer(wallet2, 1000, "1234"));
        System.out.println("Self transfer: " + wallet1.transfer(wallet1, 100, "1234"));
        System.out.println("Null receiver: " + wallet1.transfer(null, 100, "1234"));

        System.out.println("Insufficient balance: " + wallet2.withdraw(2000, "4321"));
        System.out.println("Daily limit exceeded: " + wallet1.withdraw(3000, "1234"));

        System.out.println("Invalid PIN change: " + wallet1.changePin("1234", "12"));
        System.out.println("Valid PIN change: " + wallet1.changePin("1234", "5678"));

        System.out.println("Old PIN: " + wallet1.withdraw(100, "1234"));
        System.out.println("New PIN: " + wallet1.withdraw(100, "5678"));

               try {
            new MoMoWallet("John", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Wallet 1 transactions: " + wallet1.getTransactionCount());
        System.out.println("Wallet 2 transactions: " + wallet2.getTransactionCount());

        System.out.println(wallet1);
        System.out.println(wallet2);
    }
}