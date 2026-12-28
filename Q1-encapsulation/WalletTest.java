// Name: <Suad Huseini> | ID: <22462447> | Question 1: Encapsulation

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet w1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet w2 = new MoMoWallet("Kwame Boateng", "0209876543", "4321");

        System.out.println("Valid deposit (1500): " + w1.deposit(1500.0));
        System.out.println("Invalid deposit (-50): " + w1.deposit(-50.0));
        System.out.println("Withdraw wrong PIN: " + w1.withdraw(200.0, "9999"));
        System.out.println("Valid withdraw (300): " + w1.withdraw(300.0, "1234"));
        System.out.println("Transfer 500 to w2: " + w1.transfer(w2, 500.0, "1234"));
        System.out.println("Withdraw more than balance (5000): " + w1.withdraw(5000.0, "1234"));

        // Push daily limit close to 5000, then test exceeding it
        w1.deposit(6000.0);
        System.out.println("Withdraw 4200 (within 5000 limit): " + w1.withdraw(4200.0, "1234"));
        System.out.println("Withdraw 100 (breaks 5000 daily limit): " + w1.withdraw(100.0, "1234"));

        System.out.println("Change PIN (1234 -> 5678): " + w1.changePin("1234", "5678"));
        System.out.println("Withdraw with new PIN (100): " + w1.withdraw(100.0, "5678"));

        try {
            new MoMoWallet("Invalid User", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone number: " + e.getMessage());
        }

        System.out.println("--- Final Wallets ---");
        System.out.println(w1);
        System.out.println(w2);
    }
}